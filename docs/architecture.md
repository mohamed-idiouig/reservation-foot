# Architecture MVC
Le navigateur envoie une requête HTTP à une Servlet du package `controller`. La Servlet appelle un service pour appliquer les règles métier, puis un DAO pour interroger MySQL via JDBC. Les données sont placées dans les attributs de requête et affichées par une JSP dans `WEB-INF/views`.

`ReservationService` construit les 14 heures autorisées et retire les heures confirmées; `AvailabilityServlet` expose ce résultat en JSON. Lors de la confirmation, le service vérifie terrain actif, date, heure et coordonnées, verrouille le terrain, insère le client et la réservation dans une transaction. La contrainte unique SQL reste la dernière protection contre les accès concurrents.
