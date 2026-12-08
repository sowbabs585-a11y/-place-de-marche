package sn.isep.service;

import java.math.BigDecimal;

public interface PaiementGateway {
    ResultatPaiement payer(String reference, BigDecimal montant);
}