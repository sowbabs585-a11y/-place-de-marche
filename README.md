# Place de marché multi-vendeurs
Projet Java 17 / Swing / MySQL 8 / JDBC / Maven, basé sur l'énoncé ISEP 2026-2027.

## Prérequis
- JDK 17
- Maven 3.9+
- MySQL 8

## Installation
1. Exécuter `sql/schema.sql` dans MySQL.
2. Exécuter `sql/data.sql`.
3. Modifier `src/main/resources/config.properties` avec vos identifiants MySQL.
4. À la racine : `mvn clean compile`, puis `mvn test`, `mvn package`.
5. Lancer avec `mvn exec:java`.

## État de cette livraison
Cette archive fournit le socle Maven, la structure en couches, le schéma relationnel initial, les énumérations métier, un modèle d'offre avec réservation, le calcul de commission, une passerelle de paiement simulée, une première fenêtre Swing et des tests JUnit.
Ce n'est pas encore une implémentation complète des 33 exigences : les DAO/services/écrans de chaque module, la sécurité PBKDF2, les transactions de commande, la recherche à facettes, l'impression, les optimisations et les campagnes de charge restent à développer et valider.
