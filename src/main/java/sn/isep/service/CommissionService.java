package sn.isep.service;
import java.math.BigDecimal;import java.math.RoundingMode;
public class CommissionService {
 public BigDecimal calculer(BigDecimal prix,int quantite,BigDecimal taux){
  if(prix==null||taux==null||quantite<=0||taux.signum()<0)throw new IllegalArgumentException("Données de commission invalides");
  return prix.multiply(BigDecimal.valueOf(quantite)).multiply(taux).setScale(2,RoundingMode.HALF_UP);
 }
}