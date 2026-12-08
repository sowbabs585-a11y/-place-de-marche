# Architecture
- modele : objets métier et énumérations, sans JDBC.
- dao : interfaces et implémentations JDBC, PreparedStatement.
- service : règles métier, transactions et exceptions.
- ui : écrans Swing uniquement.
- util : configuration et accès JDBC.
Les transactions de commande doivent réserver le stock dans une transaction JDBC et utiliser `SELECT ... FOR UPDATE` afin d'empêcher la survente.
