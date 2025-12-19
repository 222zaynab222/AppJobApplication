# Guide d'Installation - Backend Laravel

## Étape 1 : Prérequis

Assurez-vous d'avoir installé :
- PHP 8.1 ou supérieur
- Composer
- MySQL 5.7+ ou 8.0+

Vérifiez vos installations :
```bash
php -v
composer --version
mysql --version
```

## Étape 2 : Installation de Composer

Si Composer n'est pas installé :
```bash
# Sur Mac/Linux
curl -sS https://getcomposer.org/installer | php
sudo mv composer.phar /usr/local/bin/composer

# Sur Windows
# Téléchargez et installez depuis https://getcomposer.org/download/
```

## Étape 3 : Installation des dépendances

```bash
cd backend
composer install
```

## Étape 4 : Configuration de l'environnement

1. Copiez le fichier `.env.example` :
```bash
cp .env.example .env
```

2. Générez la clé d'application :
```bash
php artisan key:generate
```

3. Éditez le fichier `.env` et configurez votre base de données :
```env
DB_CONNECTION=mysql
DB_HOST=127.0.0.1
DB_PORT=3306
DB_DATABASE=jobsearch
DB_USERNAME=root
DB_PASSWORD=votre_mot_de_passe
```

## Étape 5 : Création de la base de données

Connectez-vous à MySQL :
```bash
mysql -u root -p
```

Créez la base de données :
```sql
CREATE DATABASE jobsearch CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
EXIT;
```

## Étape 6 : Exécution des migrations

```bash
php artisan migrate
```

## Étape 7 : (Optionnel) Données de test

Pour remplir la base de données avec des données de test :
```bash
php artisan db:seed
```

Cela créera :
- Un utilisateur de test (test@example.com / password)
- 5 offres d'emploi de test

## Étape 8 : Démarrage du serveur

```bash
php artisan serve
```

Le serveur sera accessible sur `http://localhost:8000`

Pour tester, ouvrez votre navigateur et allez sur :
- `http://localhost:8000` - Page d'accueil de l'API
- `http://localhost:8000/api/jobs` - Liste des offres (nécessite authentification)

## Configuration pour un serveur en ligne

Pour déployer en production :

1. Modifiez `.env` :
```env
APP_ENV=production
APP_DEBUG=false
APP_URL=https://votre-domaine.com
```

2. Optimisez Laravel :
```bash
php artisan config:cache
php artisan route:cache
php artisan view:cache
```

3. Configurez votre serveur web (Apache/Nginx) pour pointer vers le dossier `public/`

## Dépannage

### Erreur "Class not found"
```bash
composer dump-autoload
```

### Erreur de connexion à la base de données
- Vérifiez que MySQL est démarré
- Vérifiez les identifiants dans `.env`
- Testez la connexion : `mysql -u root -p`

### Erreur de permissions
Sur Linux/Mac, donnez les permissions d'écriture :
```bash
chmod -R 775 storage bootstrap/cache
```

