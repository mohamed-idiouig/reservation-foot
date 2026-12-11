-- Migration non destructive pour une base existante.
USE reservation_foot_db;
-- 1) Contrôler les conflits AVANT de créer l'index. Ne supprimer aucune ligne.
SELECT terrain_id,date_reservation,heure_debut,COUNT(*) AS nb
FROM reservation WHERE statut='CONFIRMEE'
GROUP BY terrain_id,date_reservation,heure_debut HAVING COUNT(*)>1;
-- Si la requête précédente retourne des lignes, résoudre manuellement les conflits
-- avec le propriétaire des données avant de poursuivre.
-- 2) Vérifier que la colonne n'existe pas déjà. Si elle existe, passer à l'index.
ALTER TABLE reservation ADD COLUMN active_slot TINYINT
 GENERATED ALWAYS AS (CASE WHEN statut='CONFIRMEE' THEN 1 ELSE NULL END) STORED;
-- 3) Créer l'index unique. L'opération échouera sans supprimer de données si doublons.
CREATE UNIQUE INDEX uq_reservation_active
 ON reservation(terrain_id,date_reservation,heure_debut,active_slot);
-- 4) Vérifier la contrainte métier côté application : créneaux entiers entre 09:00 et 22:00.
