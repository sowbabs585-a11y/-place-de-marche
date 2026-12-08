package sn.isep.service;

public record ResultatPaiement(boolean accepte, String transactionId, String message) {
}