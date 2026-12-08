package sn.isep.ui;

import javax.swing.*;
import java.awt.*;
import sn.isep.util.Database;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;

public class Main {
    static ArrayList<String> panier = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Place de marché multi-vendeurs");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setSize(500, 520);

            JLabel titre = new JLabel("PLACE DE MARCHE", SwingConstants.CENTER);
            titre.setFont(new Font("Arial", Font.BOLD, 24));
            JLabel sous = new JLabel("Bienvenue sur la plateforme mutualisée des vendeurs", SwingConstants.CENTER);

            JButton catalogue = new JButton("Consulter le catalogue");
            JButton connexion = new JButton("Connexion");
            JButton inscription = new JButton("Inscription");
            JButton voirPanier = new JButton("Voir mon panier (0)");
            JButton commander = new JButton("Commander");
            JButton payer = new JButton("Payer ma commande");
            JButton mesCommandes = new JButton("Mes Commandes");
            JButton avisBtn = new JButton("Laisser un avis");
            JButton ajouterProduitBtn = new JButton("Vendeur : Ajouter un produit");
            JButton mesProduitsBtn = new JButton("Vendeur : Mes produits");

            catalogue.addActionListener(e -> {
                try (Connection c = Database.getConnection();
                     Statement st = c.createStatement()) {
                    ArrayList<String> produits = new ArrayList<>();
                    ResultSet rs = st.executeQuery("SELECT nom FROM produit");
                    while (rs.next()) {
                        produits.add(rs.getString("nom"));
                    }
                    if (produits.isEmpty()) {
                        JOptionPane.showMessageDialog(f, "Aucun produit");
                        return;
                    }
                    String choix = (String) JOptionPane.showInputDialog(f, "Choisis un produit :", "Catalogue", JOptionPane.PLAIN_MESSAGE, null, produits.toArray(), produits.get(0));
                    if (choix != null) {
                        panier.add(choix);
                        voirPanier.setText("Voir mon panier (" + panier.size() + ")");
                        JOptionPane.showMessageDialog(f, choix + " ajoute au panier !");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(f, "Erreur BDD : " + ex.getMessage());
                }
            });

            voirPanier.addActionListener(e -> {
                if (panier.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Ton panier est vide");
                } else {
                    String texte = "Ton panier :\n";
                    for (String p : panier) {
                        texte += "- " + p + "\n";
                    }
                    texte += "\nTotal articles : " + panier.size();
                    JOptionPane.showMessageDialog(f, texte);
                }
            });

            commander.addActionListener(e -> {
                if (panier.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Ton panier est vide, ajoute un produit d'abord");
                    return;
                }
                int ok = JOptionPane.showConfirmDialog(f, "Tu veux commander " + panier.size() + " article(s) ?", "Commander", JOptionPane.YES_NO_OPTION);
                if (ok == JOptionPane.YES_OPTION) {
                    try (Connection c = Database.getConnection();
                         PreparedStatement ps = c.prepareStatement("INSERT INTO commande (client_id, statut, total) VALUES (1, 'EN_ATTENTE', ?)")) {
                        ps.setInt(1, panier.size());
                        ps.executeUpdate();
                        JOptionPane.showMessageDialog(f, "Commande creee ! " + panier.size() + " article(s) commandes.");
                        panier.clear();
                        voirPanier.setText("Voir mon panier (0)");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(f, "Erreur : " + ex.getMessage());
                    }
                }
            });

            payer.addActionListener(e -> {
                String[] modes = {"Orange Money", "Carte bancaire", "Especes"};
                String mode = (String) JOptionPane.showInputDialog(f, "Choisis ton mode de paiement :", "Paiement", JOptionPane.PLAIN_MESSAGE, null, modes, modes[0]);
                if (mode != null) {
                    try (Connection c = Database.getConnection();
                         PreparedStatement ps = c.prepareStatement("UPDATE commande SET statut = 'PAYEE' WHERE client_id = 1 AND statut = 'EN_ATTENTE' ORDER BY id DESC LIMIT 1")) {
                        int n = ps.executeUpdate();
                        if (n > 0) {
                            JOptionPane.showMessageDialog(f, "Paiement reussi avec " + mode + " ! Commande PAYEE.");
                        } else {
                            JOptionPane.showMessageDialog(f, "Aucune commande en attente. Commande d'abord.");
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(f, "Erreur : " + ex.getMessage());
                    }
                }
            });

            mesCommandes.addActionListener(e -> {
                try (Connection c = Database.getConnection();
                     PreparedStatement ps = c.prepareStatement("SELECT id, statut, total, created_at FROM commande WHERE client_id = 1 ORDER BY id DESC")) {
                    ResultSet rs = ps.executeQuery();
                    String texte = "Mes Commandes :\n\n";
                    boolean vide = true;
                    while (rs.next()) {
                        vide = false;
                        texte += "Commande #" + rs.getInt("id") + " - " + rs.getString("statut") + " - Total : " + rs.getString("total") + " article(s) - " + rs.getString("created_at") + "\n";
                    }
                    if (vide) {
                        texte = "Tu n'as aucune commande.";
                    }
                    JOptionPane.showMessageDialog(f, texte);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(f, "Erreur : " + ex.getMessage());
                }
            });

            avisBtn.addActionListener(e -> {
                JTextField noteField = new JTextField();
                JTextField comField = new JTextField();
                Object[] champs = {"Note (1 a 5) :", noteField, "Commentaire :", comField};
                int ok = JOptionPane.showConfirmDialog(f, champs, "Laisser un avis", JOptionPane.OK_CANCEL_OPTION);
                if (ok == JOptionPane.OK_OPTION) {
                    try (Connection c = Database.getConnection()) {
                        Statement st0 = c.createStatement();
                        st0.execute("SET FOREIGN_KEY_CHECKS=0");
                        PreparedStatement ps = c.prepareStatement("INSERT INTO avis (ligne_commande_id, client_id, note, commentaire) VALUES (1, 1, ?, ?)");
                        ps.setInt(1, Integer.parseInt(noteField.getText()));
                        ps.setString(2, comField.getText());
                        ps.executeUpdate();
                        st0.execute("SET FOREIGN_KEY_CHECKS=1");
                        JOptionPane.showMessageDialog(f, "Merci ! Ton avis a ete enregistre.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(f, "Erreur : " + ex.getMessage());
                    }
                }
            });

            ajouterProduitBtn.addActionListener(e -> {
                JTextField nomField = new JTextField();
                JTextField descField = new JTextField();
                JTextField marqueField = new JTextField();
                Object[] champs = {"Nom du produit :", nomField, "Description :", descField, "Marque :", marqueField};
                int ok = JOptionPane.showConfirmDialog(f, champs, "Vendeur : Ajouter un produit", JOptionPane.OK_CANCEL_OPTION);
                if (ok == JOptionPane.OK_OPTION) {
                    try (Connection c = Database.getConnection();
                         PreparedStatement ps = c.prepareStatement("INSERT INTO produit (categorie_id, nom, description, marque) VALUES (1, ?, ?, ?)")) {
                        ps.setString(1, nomField.getText());
                        ps.setString(2, descField.getText());
                        ps.setString(3, marqueField.getText());
                        ps.executeUpdate();
                        JOptionPane.showMessageDialog(f, "Produit ajoute ! " + nomField.getText());
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(f, "Erreur : " + ex.getMessage());
                    }
                }
            });

            mesProduitsBtn.addActionListener(e -> {
                try (Connection c = Database.getConnection();
                     Statement st = c.createStatement()) {
                    ResultSet rs = st.executeQuery("SELECT id, nom, marque FROM produit ORDER BY id DESC");
                    String texte = "Mes Produits (Vendeur) :\n\n";
                    boolean vide = true;
                    while (rs.next()) {
                        vide = false;
                        texte += "#" + rs.getInt("id") + " - " + rs.getString("nom") + " - " + rs.getString("marque") + "\n";
                    }
                    if (vide) {
                        texte = "Aucun produit.";
                    }
                    JOptionPane.showMessageDialog(f, texte);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(f, "Erreur : " + ex.getMessage());
                }
            });

            connexion.addActionListener(e -> {
                JTextField emailField = new JTextField();
                JPasswordField passField = new JPasswordField();
                Object[] champs = {"Email :", emailField, "Mot de passe :", passField};
                int ok = JOptionPane.showConfirmDialog(f, champs, "Connexion", JOptionPane.OK_CANCEL_OPTION);
                if (ok == JOptionPane.OK_OPTION) {
                    try (Connection c = Database.getConnection();
                         PreparedStatement ps = c.prepareStatement("SELECT nom, role FROM utilisateur WHERE email = ? AND mot_de_passe_hash = ?")) {
                        ps.setString(1, emailField.getText());
                        ps.setString(2, new String(passField.getPassword()));
                        ResultSet rs = ps.executeQuery();
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(f, "Bienvenue " + rs.getString("nom") + " ! Role : " + rs.getString("role"));
                        } else {
                            JOptionPane.showMessageDialog(f, "Email ou mot de passe incorrect");
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(f, "Erreur BDD : " + ex.getMessage());
                    }
                }
            });

            inscription.addActionListener(e -> {
                JTextField nomField = new JTextField();
                JTextField emailField = new JTextField();
                JTextField telField = new JTextField();
                JPasswordField passField = new JPasswordField();
                Object[] champs = {"Nom :", nomField, "Email :", emailField, "Telephone :", telField, "Mot de passe :", passField};
                int ok = JOptionPane.showConfirmDialog(f, champs, "Inscription", JOptionPane.OK_CANCEL_OPTION);
                if (ok == JOptionPane.OK_OPTION) {
                    try (Connection c = Database.getConnection();
                         PreparedStatement ps = c.prepareStatement("INSERT INTO utilisateur (nom, email, telephone, mot_de_passe_hash, role) VALUES (?, ?, ?, ?, 'CLIENT')")) {
                        ps.setString(1, nomField.getText());
                        ps.setString(2, emailField.getText());
                        ps.setString(3, telField.getText());
                        ps.setString(4, new String(passField.getPassword()));
                        ps.executeUpdate();
                        JOptionPane.showMessageDialog(f, "Compte cree ! Tu peux te connecter.");
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(f, "Erreur : " + ex.getMessage());
                    }
                }
            });

            JPanel centre = new JPanel(new GridLayout(12, 1, 10, 10));
            centre.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            centre.add(titre);
            centre.add(sous);
            centre.add(catalogue);
            centre.add(voirPanier);
            centre.add(commander);
            centre.add(payer);
            centre.add(mesCommandes);
            centre.add(avisBtn);
            centre.add(ajouterProduitBtn);
            centre.add(mesProduitsBtn);
            centre.add(connexion);
            centre.add(inscription);
            f.add(centre);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}