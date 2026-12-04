# ReservationVoyage

Application web de réservation de voyages. Projet personnel destiné à servir de démo pour des recruteurs et des clients freelance : le code doit rester propre, lisible et bien présenté.

## Stack
- Backend : Java 17+, Spring Boot 3.x, Maven, Spring Data JPA, Spring Security + JWT (jjwt)
- Base de données : MySQL
- Frontend : Angular (appelle l'API sur http://localhost:8080, CORS autorisé pour http://localhost:4200)
- Package racine Java : `com.Voyaga.ReservationVoyage`

## Architecture
- `model` : entités JPA (User, Role, et plus tard Voyage, Reservation)
- `repository` : interfaces Spring Data
- `dto` : objets d'entrée/sortie de l'API (records Java), jamais d'entité exposée directement
- `service` : logique métier
- `security` : JwtService, JwtAuthFilter, SecurityConfig
- `controller` : endpoints REST sous `/api/...`

## Commandes
- Lancer le backend : depuis IntelliJ (classe `ReservationVoyageApplication`, bouton Run) ou `mvn spring-boot:run` si Maven est installé
- Lancer les tests : `mvn test`
- Frontend (dans le dossier Angular) : `npm install`, `ng serve`, `ng test`

## Règles à respecter
- `src/main/resources/application.properties` est ignoré par Git (il contient la clé JWT) ; le modèle publiable est `application.properties.example`.
- Ne jamais écrire de secret en clair dans le code ou dans un fichier versionné (clé JWT, mot de passe MySQL, clés API). Utiliser des variables d'environnement.
- Ne pas modifier `SecurityConfig` ni la logique JWT sans m'expliquer le changement avant.
- Le rôle ADMIN ne doit jamais pouvoir être obtenu depuis l'inscription publique.
- Valider les entrées de l'API (`@Valid`) et renvoyer des erreurs HTTP claires (400, 401, 403, 404, 409).
- Ajouter ou mettre à jour des tests pour chaque fonctionnalité ou correction.
- Faire de petites modifications, et proposer un message de commit clair en français après chaque étape.
- Avant de supprimer ou renommer des fichiers, me demander confirmation.
- `TestController` est temporaire : il sera supprimé quand l'authentification sera validée.

## Avancement
- [x] Authentification (inscription, connexion, rôles CLIENT/ADMIN, JWT)
- [x] Voyages : consultation publique, CRUD réservé à l'ADMIN
- [x] Réservations : création avec contrôle des places, annulation, historique, vue ADMIN
- [x] Gestion des erreurs JSON (`GlobalExceptionHandler`), données de démo (`DataInitializer`)
- [ ] Tests automatisés (services, sécurité)
- [ ] Documentation de l'API (Swagger), Docker, déploiement en ligne
- [ ] Interface Angular
- [ ] README avec captures d'écran et lien vers la démo
- `TestController` est temporaire : à supprimer.
- `api-tests.http` : requêtes de test pour le client HTTP d'IntelliJ.
