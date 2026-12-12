# Reservation Foot — Jakarta EE / Tomcat 10.0

Application Maven WAR en Java 17, Jakarta Servlet 5.0, JSP 3.0, JDBC et MySQL/XAMPP. Interface en français. Aucune dépendance Docker.

**Note de support :** Tomcat 10.0.x correspond bien à Servlet 5.0 / JSP 3.0, mais cette branche est en fin de vie (EOL depuis le 31 octobre 2022). Elle est conservée ici pour respecter votre environnement demandé; ne l’exposez pas en production.

## Prérequis
- JDK 17 (Eclipse compiler compliance 17)
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 10.0.x
- XAMPP avec MySQL/MariaDB démarré
- Maven 3.8+

## Installation de la base
1. Démarrer MySQL dans XAMPP.
2. Ouvrir `http://localhost/phpmyadmin`.
3. Importer `sql/schema.sql`, puis `sql/data.sql`.
4. Vérifier `src/main/resources/db.properties` (valeurs XAMPP par défaut : root / mot de passe vide).

Pour une base déjà existante, lire d'abord `sql/upgrade-existing.sql`. Exécuter la requête de détection des doublons avant l'index unique. La migration ne supprime aucune réservation. Si des doublons confirmés existent, les arbitrer manuellement avant l'index.

## Import Eclipse
1. File → Import → Maven → Existing Maven Projects.
2. Choisir le dossier `reservation-foot` puis Finish.
3. Clic droit → Maven → Update Project.
4. Project → Properties → Java Compiler : 17.
5. Dans Servers, ajouter Apache Tomcat 10.0.x puis Add and Remove pour ajouter le projet.
6. Démarrer Tomcat. Le WAR/context path est `reservation-foot` : `http://localhost:8080/reservation-foot/`.
7. Réalisé par : Mohamed Idiouig & Jabit Mhamud

En ligne de commande : `mvn clean package`, puis déployer `target/reservation-foot.war` dans Tomcat 10.0.x.

## Comptes de démonstration
- `admin@foot.ma` / `admin123` (ADMIN)
- `employe@foot.ma` / `employe123` (EMPLOYE)
Les SHA-256 fournis sont acceptés à la première connexion puis remplacés par BCrypt. Ne pas réinitialiser les hashes après cette migration automatique.

## Réservation
Ouverture tous les jours, 09:00–23:00, créneaux d'une heure (départs 09:00 à 22:00). L'API `/availability` retourne uniquement les créneaux libres. Le serveur revalide les dates/heures et le prix en base. L'index unique sur `(terrain_id,date_reservation,heure_debut,active_slot)` empêche les doublons confirmés; les lignes annulées ont `active_slot=NULL` et ne bloquent pas la reprise du créneau.

## Architecture
- `model` : objets Terrain, Client, Reservation, Utilisateur.
- `dao` : requêtes JDBC paramétrées.
- `service` : règles de disponibilité, validation, confirmation, authentification.
- `controller` : Servlets HTTP et étapes de réservation.
- `filter` : contrôle de session et de rôle.
- `config` : connexion JDBC.
- `WEB-INF/views` : JSP non accessibles directement, JSTL/EL.

## Limites et vérifications
Le projet est généré pour Tomcat 10.0.x et n'emploie que `jakarta.servlet.*`. Une vérification syntaxique Java a été effectuée avec des interfaces de compilation simulées pour les API externes. La compilation Maven réelle, la connexion MySQL et le déploiement Tomcat n’ont pas pu être exécutés ici : Maven, MySQL et Tomcat ne sont pas disponibles dans l’environnement de génération. Exécutez `mvn clean package` dans votre environnement avant le déploiement. Un filtre CSRF vérifie les formulaires POST. En production HTTPS, activer aussi l’attribut `secure` des cookies et conserver l’échappement HTML des données dynamiques.

