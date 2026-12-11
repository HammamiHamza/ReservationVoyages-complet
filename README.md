# ReservationVoyage — API de réservation de voyages

Application web de réservation de voyages : un visiteur consulte les voyages, un client connecté réserve des places et gère ses réservations, un administrateur gère le catalogue.

> Frontend Angular 17 : dépôt séparé `ReservationVoyages-frontend` (communication uniquement par l'API REST).

![Capture d'écran](docs/capture-accueil.png)

## Fonctionnalités
- Inscription et connexion avec **JWT**, rôles **CLIENT** et **ADMIN**
- Voyages : consultation publique, recherche par destination, CRUD réservé à l'ADMIN
- Réservations : contrôle des places disponibles, prix total calculé, annulation (places restituées), historique du client
- Verrou en base pour éviter de vendre deux fois la dernière place
- Erreurs JSON claires (400, 401, 403, 404, 409) et validation des données
- Documentation interactive **Swagger UI**
- Tests unitaires et intégration continue (GitHub Actions)

## Technologies
Java 17 · Spring Boot 3.5 · Spring Security · JWT (jjwt) · Spring Data JPA / Hibernate · MySQL · Maven · JUnit 5 / Mockito · springdoc-openapi

## Architecture
```
src/main/java/com/Voyaga/ReservationVoyage/
├── controller/   endpoints REST (AuthController, VoyageController, ReservationController)
├── service/      logique métier (AuthService, VoyageService, ReservationService)
├── repository/   accès aux données (Spring Data JPA)
├── model/        entités JPA (User, Voyage, Reservation)
├── dto/          objets d'entrée/sortie de l'API
├── security/     JWT, filtre d'authentification, règles d'accès
├── exception/    gestion centralisée des erreurs
└── config/       Swagger, données de démonstration
```

## Lancer le projet
Prérequis : Java 17+, MySQL démarré (par exemple avec XAMPP).

1. Copier `src/main/resources/application.properties.example` vers `application.properties`.
2. Renseigner l'accès MySQL et une clé JWT (`openssl rand -base64 32`).
3. Lancer `ReservationVoyageApplication` depuis l'IDE, ou `mvn spring-boot:run`.

L'API démarre sur http://localhost:8080 et la base `reservation_voyage` est créée automatiquement.
Avec `app.seed.enabled=true`, un compte admin et 5 voyages de démonstration sont créés au premier démarrage.

## Documentation de l'API
Swagger UI : http://localhost:8080/swagger-ui/index.html
Le fichier `api-tests.http` contient des requêtes prêtes à l'emploi (client HTTP d'IntelliJ).

| Méthode | Route | Accès | Description |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Créer un compte client |
| POST | `/api/auth/login` | Public | Se connecter, reçoit un token JWT |
| GET | `/api/voyages?destination=` | Public | Lister / rechercher les voyages |
| GET | `/api/voyages/{id}` | Public | Détail d'un voyage |
| POST / PUT / DELETE | `/api/voyages` | ADMIN | Créer, modifier, supprimer un voyage |
| POST | `/api/reservations` | Connecté | Réserver des places |
| GET | `/api/reservations/me` | Connecté | Mes réservations |
| PATCH | `/api/reservations/{id}/cancel` | Connecté | Annuler une réservation |
| GET | `/api/admin/reservations` | ADMIN | Toutes les réservations |

## Tests
```
mvn test
```
Les tests unitaires couvrent les règles métier (places, prix, annulation, droits d'accès) et le service JWT (token valide, expiré, falsifié).

## Pistes d'amélioration
Pagination, images des voyages, paiement en ligne, Docker Compose, tests d'intégration avec base de données.
