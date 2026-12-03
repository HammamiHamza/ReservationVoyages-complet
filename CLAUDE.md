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
- Lancer le backend : `mvnw spring-boot:run` (Windows : `mvnw.cmd spring-boot:run`)
- Lancer les tests : `mvnw test`
- Frontend (dans le dossier Angular) : `npm install`, `ng serve`, `ng test`

## Règles à respecter
- Ne jamais écrire de secret en clair dans le code ou dans un fichier versionné (clé JWT, mot de passe MySQL, clés API). Utiliser des variables d'environnement.
- Ne pas modifier `SecurityConfig` ni la logique JWT sans m'expliquer le changement avant.
- Le rôle ADMIN ne doit jamais pouvoir être obtenu depuis l'inscription publique.
- Valider les entrées de l'API (`@Valid`) et renvoyer des erreurs HTTP claires (400, 401, 403, 404, 409).
- Ajouter ou mettre à jour des tests pour chaque fonctionnalité ou correction.
- Faire de petites modifications, et proposer un message de commit clair en français après chaque étape.
- Avant de supprimer ou renommer des fichiers, me demander confirmation.
- `TestController` est temporaire : il sera supprimé quand l'authentification sera validée.

## Prochaines étapes prévues
1. Valider l'authentification (inscription, connexion, rôles CLIENT/ADMIN)
2. Gestion des voyages (CRUD réservé à l'ADMIN, consultation et recherche pour tous)
3. Réservations (création avec vérification de disponibilité, annulation, historique du client)
4. Documentation de l'API (Swagger), tests, Docker, déploiement en ligne
5. README avec captures d'écran et lien vers la démo