package sn.isep.modele;
public class Produit {
 private int id, categorieId; private String nom, description, marque;
 public Produit(int id,String nom,String description,String marque,int categorieId){this.id=id;this.nom=nom;this.description=description;this.marque=marque;this.categorieId=categorieId;}
 public int getId(){return id;} public String getNom(){return nom;} public String getDescription(){return description;} public String getMarque(){return marque;} public int getCategorieId(){return categorieId;}
}