# Système de Suivi des Médailles Olympiques

Une application backend Spring Boot complète développée pour gérer les athlètes, compétitions et médailles olympiques de manière robuste et performante.

##  Technologies Utilisées
- **Core** : Spring Boot 3.x, Java 17
- **Données** : Spring Data JPA, Hibernate, Base de données MySQL
- **Qualité & Sécurité** : Bean Validation (Jakarta), Lombok
- **Tests** : JUnit 5, Mockito, Spring Boot Test

## 🛠️ Configuration et Lancement
1. Assurez-vous d'avoir une instance **MySQL** fonctionnant sur `localhost:3306`.
2. Mettez à jour (si nécessaire) le mot de passe SQL dans `src/main/resources/application.properties` (spring.datasource.password).
3. À la racine du projet (`medail`), compilez et démarrez le projet via Maven :
   ```
   mvn clean install
   mvn spring-boot:run
   ```
   L'application démarrera par défaut sur le port **8000**.

## 📚 Points d'Entrée REST (Endpoints)

L'API utilise les bonnes pratiques de routage REST et valide l'intégrité des données entrantes.

### Pays (`/api/v1/pays`)
- `GET /` : Liste complète des pays
- `POST /` : Enregistrer un nouveau pays
- `GET /{id}` : Obtenir un pays spécifique

### Athlètes (`/api/v1/athletes`)
- `GET /` : Liste de tous les sportifs
- `POST /` : Immatriculer un nouvel athlète (Requiert un `paysId` valide)
- `GET /pays/{paysId}` : Trouver tous les athlètes de la délégation d'un pays.

### Compétitions (`/api/v1/competitions`)
- `GET /` : Visualiser le calendrier sportif
- `POST /` : Planifier une nouvelle compétition

### Médailles (`/api/v1/medailles`)
- `POST /` : Attribuer une médaille en temps réel. Requiert l'identifiant de la compétition, l'athlète et le niveau de la récompense (OR, ARGENT, BRONZE).
- `GET /athlete/{athleteId}` : Historique des médailles gagnées par ce participant.

### Analytiques Classements (`/api/v1/classement`)
- `GET /` : Tableau officiel des médailles trié par le total des victoires (par défaut).
- `GET /?tri=or` : Classement qualitatif centré sur les médailles d'or.
- `GET /?tri=points` : Classement pondéré (Or = 3 pts, Argent = 2 pts, Bronze = 1 pt).
- `GET /pays/{paysId}` : Données et statistiques ciblées d'une délégation en particulier.


