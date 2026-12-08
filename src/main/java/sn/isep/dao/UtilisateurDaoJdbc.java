package sn.isep.dao;
import sn.isep.modele.*;import sn.isep.util.Database;import java.sql.*;import java.util.Optional;
public class UtilisateurDaoJdbc implements UtilisateurDao {
 public Optional<Utilisateur> trouverParEmail(String email)throws SQLException{
  String sql="SELECT id,nom,email,telephone,mot_de_passe_hash,role FROM utilisateur WHERE email=?";
  try(Connection c=Database.getConnection();PreparedStatement ps=c.prepareStatement(sql)){ps.setString(1,email);try(ResultSet rs=ps.executeQuery()){if(!rs.next())return Optional.empty();return Optional.of(new Utilisateur(rs.getInt("id"),rs.getString("nom"),rs.getString("email"),rs.getString("telephone"),rs.getString("mot_de_passe_hash"),Role.valueOf(rs.getString("role"))));}}
 }
 public boolean ajouter(Utilisateur u)throws SQLException{return false; /* Inscription complète à relier au hachage PBKDF2 dans le service. */}
}