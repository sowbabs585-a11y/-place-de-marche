package sn.isep.service;

import java.math.BigDecimal;
import java.util.UUID;

public class PaiementSimule implements PaiementGateway {
    public ResultatPaiement payer(String reference, BigDecimal montant) {
        if (montant == null || montant.signum() <= 0) {
            return new ResultatPaiement(false, null, "Montant invalide");
        }
        return new ResultatPaiement(true, "TEST-" + UUID.randomUUID(), "Paiement simulé accepté");
    }
}