# Application de Recherche d'Emploi

Application mobile Android native (Kotlin) avec backend Laravel (API) et base de données MySQL.

## Structure du Projet

```
JobSearch/
├── app/                    # Application Android (Kotlin)
│   ├── src/main/java/com/example/jobsearch/
│   │   ├── data/           # Modèles, API, Repository, Room
│   │   ├── ui/             # Écrans, Navigation, ViewModels
│   │   └── MainActivity.kt
│   └── build.gradle.kts
├── backend/                # Backend Laravel
│   ├── app/
│   │   ├── Http/Controllers/Api/
│   │   └── Models/
│   ├── database/migrations/
│   ├── routes/api.php
│   └── composer.json
└── README.md
```

## Prérequis

### Pour l'application Android :
- Android Studio (version récente)
- JDK 11+
- Android SDK (API 24+)

### Pour le backend Laravel :
- PHP 8.1+
- Composer
- MySQL 5.7+ ou 8.0+
- Extension PHP : pdo_mysql, mbstring, xml, openssl

## Installation

### 1. Application Android

1. Ouvrez le projet dans Android Studio
2. Synchronisez Gradle (Android Studio le fera automatiquement)
3. Configurez l'URL de l'API dans `ApiClient.kt` :
   - Pour l'émulateur : `http://10.0.2.2:8000/`
   - Pour un appareil physique : `http://VOTRE_IP_LOCALE:8000/`

### 2. Backend Laravel

1. Naviguez vers le dossier backend :
```bash
cd backend
```

2. Installez les dépendances :
```bash
composer install
```

3. Copiez le fichier `.env.example` vers `.env` :
```bash
cp .env.example .env
```

4. Générez la clé d'application :
```bash
php artisan key:generate
```

5. Configurez votre base de données dans `.env` :
```env
DB_CONNECTION=mysql
DB_HOST=127.0.0.1
DB_PORT=3306
DB_DATABASE=jobsearch
DB_USERNAME=root
DB_PASSWORD=votre_mot_de_passe
```

6. Créez la base de données MySQL :
```sql
CREATE DATABASE jobsearch;
```

7. Exécutez les migrations :
```bash
php artisan migrate
```

8. (Optionnel) Remplissez avec des données de test :
```bash
php artisan db:seed
```

9. Démarrez le serveur :
```bash
php artisan serve
```

Le serveur sera accessible sur `http://localhost:8000`

## Configuration de l'API pour Android

### Pour l'émulateur Android :
L'URL par défaut `http://10.0.2.2:8000/` fonctionne directement.

### Pour un appareil physique :
1. Trouvez l'IP locale de votre machine :
   - Windows : `ipconfig`
   - Mac/Linux : `ifconfig` ou `ip addr`
2. Modifiez `ApiClient.kt` et remplacez l'URL par : `http://VOTRE_IP:8000/`
3. Assurez-vous que votre appareil et votre ordinateur sont sur le même réseau WiFi

## Fonctionnalités

### Application Android :
- ✅ Authentification (Inscription/Connexion)
- ✅ Liste des offres d'emploi avec recherche
- ✅ Détails d'une offre
- ✅ Postuler à une offre
- ✅ Voir ses candidatures
- ✅ Profil utilisateur
- ✅ Stockage local avec Room (fonctionne hors ligne)

### Backend Laravel :
- ✅ API REST complète
- ✅ Authentification avec Laravel Sanctum
- ✅ Gestion des utilisateurs
- ✅ Gestion des offres d'emploi
- ✅ Gestion des candidatures
- ✅ CORS configuré pour Android

## Base de données

### Tables :
- `users` : Utilisateurs de l'application
- `jobs` : Offres d'emploi
- `job_applications` : Candidatures des utilisateurs

## API Endpoints

### Authentication
- `POST /api/register` - Inscription
- `POST /api/login` - Connexion
- `POST /api/logout` - Déconnexion (nécessite authentification)

### User
- `GET /api/user` - Obtenir l'utilisateur actuel
- `PUT /api/user` - Mettre à jour l'utilisateur

### Jobs
- `GET /api/jobs` - Liste des offres (filtres: ?search=, ?location=, ?type=)
- `GET /api/jobs/{id}` - Détails d'une offre

### Applications
- `GET /api/applications` - Liste des candidatures
- `POST /api/applications` - Créer une candidature
- `GET /api/applications/{id}` - Détails d'une candidature

## Utilisateur de test

Après avoir exécuté le seeder :
- Email : `test@example.com`
- Mot de passe : `password`

## Développement

### Structure Android :
- **MVVM Architecture** : ViewModels pour la logique métier
- **Repository Pattern** : Séparation des données locales et distantes
- **Room Database** : Stockage local pour fonctionner hors ligne
- **Retrofit** : Client HTTP pour l'API
- **Jetpack Compose** : Interface utilisateur moderne

### Structure Laravel :
- **RESTful API** : Endpoints standards
- **Laravel Sanctum** : Authentification par token
- **Eloquent ORM** : Modèles et relations
- **Migrations** : Gestion de la base de données

## Dépannage

### L'application Android ne se connecte pas à l'API :
1. Vérifiez que le serveur Laravel est démarré
2. Vérifiez l'URL dans `ApiClient.kt`
3. Pour un appareil physique, vérifiez que l'IP est correcte
4. Vérifiez les permissions INTERNET dans `AndroidManifest.xml`

### Erreurs de base de données :
1. Vérifiez que MySQL est démarré
2. Vérifiez les identifiants dans `.env`
3. Vérifiez que la base de données existe
4. Exécutez `php artisan migrate:fresh` pour réinitialiser

## Licence

MIT

