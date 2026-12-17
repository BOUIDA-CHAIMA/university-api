# University API (Spring Boot)

API REST de la **plateforme de gestion université** : utilisateurs, groupes, historique des actions, authentification JWT.
Le front Angular se trouve dans le dépôt **university-manager**.

## Technologies
- Java 17, Spring Boot 4, Maven
- Spring Web, Spring Data JPA, Bean Validation
- Spring Security + JWT (jjwt), mots de passe hachés avec BCrypt
- MySQL / MariaDB (XAMPP)
- Swagger / OpenAPI (springdoc)

## Lancer le projet complet

### 1. Base de données
1. Démarrer **MySQL** dans XAMPP (port **3307**).
2. Créer la base `tp_jpa_gl5_soir_26` (dans phpMyAdmin). Les tables sont créées automatiquement (`ddl-auto=update`).

### 2. API (ce projet)
```bash
./mvnw spring-boot:run      # ou Run sur DemoApplication dans IntelliJ
```
L'API démarre sur **http://localhost:8081**. Documentation Swagger : http://localhost:8081/swagger-ui.html

### 3. Front Angular (dépôt university-manager)
```bash
npm install
ng serve
```
Ouvrir **http://localhost:4200** puis se connecter.

## Authentification
1. `POST /users/login` avec `{ "email": "...", "password": "..." }` renvoie un **token JWT** (valable 24 h).
2. Toutes les autres routes exigent l'en-tête `Authorization: Bearer <token>`, sinon **401**.
3. Un compte créé sans mot de passe définit son mot de passe à sa **première connexion**.

Dans Swagger : cliquer sur **Authorize** et coller le token. Dans Postman : onglet **Authorization**, type **Bearer Token**.

## Endpoints principaux
| Méthode | URL | Rôle |
|---|---|---|
| POST | /users/login | Connexion (public) |
| GET | /users/me | Utilisateur connecté |
| GET / POST | /users/ | Lister / créer |
| GET / PUT / DELETE | /users/{id} | Lire / modifier / supprimer |
| PUT | /users/{id}/password | Changer son mot de passe |
| GET | /users/{id}/groupes | Groupes d'un utilisateur |
| GET / POST | /groupes/ | Lister / créer |
| PUT / DELETE | /groupes/{id} | Modifier / supprimer |
| POST / DELETE | /groupes/{g}/users/{u} | Ajouter / retirer un membre |
| GET | /logs/ | Tout l'historique |
| GET | /logs/user/{id} | Historique d'un utilisateur |
| POST | /logs/{userId} | Enregistrer une action |

## Structure
```
src/main/java/edu/poytechmonastir/demo
├── Config        # Sécurité, CORS, Swagger, gestion des erreurs
├── Controllers   # Endpoints REST
├── DTO           # Objets échangés (login, réponse API, mot de passe)
├── Repository    # Accès aux données (Spring Data JPA)
├── Security      # JwtService (création/lecture du token) + JwtAuthFilter
└── entities      # User, Groupe, Logs
```
