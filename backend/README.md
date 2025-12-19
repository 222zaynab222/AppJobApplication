# Backend Laravel - Application de Recherche d'Emploi

## Installation

1. Assurez-vous d'avoir PHP 8.1+ et Composer installés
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

5. Configurez votre base de données MySQL dans le fichier `.env` :
```
DB_CONNECTION=mysql
DB_HOST=127.0.0.1
DB_PORT=3306
DB_DATABASE=jobsearch
DB_USERNAME=root
DB_PASSWORD=
```

6. Exécutez les migrations :
```bash
php artisan migrate
```

7. (Optionnel) Remplissez la base de données avec des données de test :
```bash
php artisan db:seed
```

8. Démarrez le serveur de développement :
```bash
php artisan serve
```

Le serveur sera accessible sur `http://localhost:8000`

## Configuration CORS

L'application est configurée pour accepter les requêtes depuis l'application Android. Assurez-vous que le fichier `config/cors.php` est correctement configuré.

## API Endpoints

### Authentication
- `POST /api/register` - Inscription
- `POST /api/login` - Connexion
- `POST /api/logout` - Déconnexion

### User
- `GET /api/user` - Obtenir l'utilisateur actuel
- `PUT /api/user` - Mettre à jour l'utilisateur

### Jobs
- `GET /api/jobs` - Liste des offres d'emploi (avec filtres: search, location, type)
- `GET /api/jobs/{id}` - Détails d'une offre

### Applications
- `GET /api/applications` - Liste des candidatures de l'utilisateur
- `POST /api/applications` - Créer une candidature
- `GET /api/applications/{id}` - Détails d'une candidature

## Base de données

### Tables
- `users` - Utilisateurs
- `jobs` - Offres d'emploi
- `job_applications` - Candidatures

