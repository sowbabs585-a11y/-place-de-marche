package sn.isep.modele;
public class Utilisateur {
 private int id; private String nom, email, telephone, motDePasseHash; private Role role;
 public Utilisateur(int id,String nom,String email,String telephone,String hash,Role role)
 {this.id=id;this.nom=nom;this.email=email;this.telephone=telephone;
    this.motDePasseHash=hash;this.role=role;}
 public int getId(){return id;} public String getNom(){return nom;} 
 public String getEmail(){return email;} public Role getRole(){return role;}
}