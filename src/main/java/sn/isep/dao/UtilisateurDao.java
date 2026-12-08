package sn.isep.dao;
import sn.isep.modele.Utilisateur;import java.sql.SQLException;import java.util.Optional;
public interface UtilisateurDao { Optional<Utilisateur> trouverParEmail(String email) throws SQLException; boolean ajouter(Utilisateur u) throws SQLException; }