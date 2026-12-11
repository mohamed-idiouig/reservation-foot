USE reservation_foot_db;
INSERT INTO utilisateur(nom,email,mot_de_passe,role) VALUES
('Administrateur Principal','admin@foot.ma','240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9','ADMIN'),
('Agent Accueil','employe@foot.ma','62c66a7a5dd70c3146618063c344e531e6d4b59e379808443ce962b3abd63c5a','EMPLOYE')
ON DUPLICATE KEY UPDATE nom=VALUES(nom), role=VALUES(role);
INSERT INTO terrain(nom,type_surface,capacite,prix_heure,image_url,actif)
SELECT 'Terrain Atlas 5v5','Gazon Synthétique FIFA Pro',10,200.00,'assets/img/terrain1.svg',TRUE
WHERE NOT EXISTS(SELECT 1 FROM terrain WHERE nom='Terrain Atlas 5v5');
INSERT INTO terrain(nom,type_surface,capacite,prix_heure,image_url,actif)
SELECT 'Terrain Zayane 7v7','Gazon Synthétique Dernière Génération',14,300.00,'assets/img/terrain2.svg',TRUE
WHERE NOT EXISTS(SELECT 1 FROM terrain WHERE nom='Terrain Zayane 7v7');
INSERT INTO terrain(nom,type_surface,capacite,prix_heure,image_url,actif)
SELECT 'Terrain Oum Er-Rbia 5v5','Gazon Hybride',10,220.00,'assets/img/terrain3.svg',TRUE
WHERE NOT EXISTS(SELECT 1 FROM terrain WHERE nom='Terrain Oum Er-Rbia 5v5');
INSERT INTO client(nom,prenom,telephone,email)
SELECT 'Alami','Youssef','0661123456','youssef.alami@email.ma' WHERE NOT EXISTS(SELECT 1 FROM client WHERE telephone='0661123456');
INSERT INTO client(nom,prenom,telephone,email)
SELECT 'Bennani','Karim','0662987654','karim.bennani@email.ma' WHERE NOT EXISTS(SELECT 1 FROM client WHERE telephone='0662987654');
