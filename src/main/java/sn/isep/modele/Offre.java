package sn.isep.modele;
import java.math.BigDecimal;
public class Offre {
 private int id, vendeurId, produitId, stockPhysique, stockReserve; private BigDecimal prix; private EtatOffre etat; private boolean active;
 public Offre(int id,int vendeurId,int produitId,BigDecimal prix,int stockPhysique,int stockReserve,EtatOffre etat,boolean active){this.id=id;this.vendeurId=vendeurId;this.produitId=produitId;this.prix=prix;this.stockPhysique=stockPhysique;this.stockReserve=stockReserve;this.etat=etat;this.active=active;}
 public int getId(){return id;} public int getStockDisponible(){return stockPhysique-stockReserve;} public BigDecimal getPrix(){return prix;}
 public void reserver(int q){if(q<=0||q>getStockDisponible())throw new IllegalArgumentException("Stock insuffisant");stockReserve+=q;}
 public void liberer(int q){if(q<=0||q>stockReserve)throw new IllegalArgumentException("Quantité invalide");stockReserve-=q;}
}