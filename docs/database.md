# Base de données
`utilisateur` contient les comptes ADMIN/EMPLOYE; `terrain` les trois terrains; `client` les coordonnées saisies au checkout; `reservation` relie un terrain et un client. Les clés étrangères conservent l'historique des réservations.

`active_slot` est une colonne générée : 1 pour CONFIRMEE, NULL pour ANNULEE. L'index unique `(terrain_id,date_reservation,heure_debut,active_slot)` autorise plusieurs lignes annulées, mais une seule réservation confirmée pour un créneau.
