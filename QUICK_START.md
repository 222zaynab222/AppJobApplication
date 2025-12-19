# Guide de Démarrage Rapide

## 🚀 Démarrage en 5 minutes

### 1. Backend Laravel (Terminal 1)

```bash
cd backend
composer install
cp .env.example .env
php artisan key:generate
```

Configurez votre base de données dans `.env` :
```env
DB_DATABASE=jobsearch
DB_USERNAME=root
DB_PASSWORD=votre_mot_de_passe
```

Créez la base de données :
```sql
mysql -u root -p
CREATE DATABASE jobsearch;
EXIT;
```

Exécutez les migrations :
```bash
php artisan migrate
php artisan db:seed
php artisan serve
```

✅ Le serveur est maintenant sur `http://localhost:8000`

### 2. Application Android

1. Ouvrez le projet dans Android Studio
2. Synchronisez Gradle (automatique)
3. Modifiez l'URL dans `app/src/main/java/com/example/jobsearch/data/api/ApiClient.kt` :
   - Émulateur : `http://10.0.2.2:8000/` (déjà configuré)
   - Appareil physique : `http://VOTRE_IP:8000/`

4. Lancez l'application sur un émulateur ou un appareil

### 3. Testez l'application

**Compte de test** (après `php artisan db:seed`) :
- Email : `test@example.com`
- Mot de passe : `password`

**Fonctionnalités à tester** :
- ✅ Inscription / Connexion
- ✅ Liste des offres d'emploi
- ✅ Recherche d'emploi
- ✅ Détails d'une offre
- ✅ Postuler à une offre
- ✅ Voir ses candidatures
- ✅ Profil utilisateur

## 📱 Pour un appareil physique Android

1. Trouvez l'IP de votre ordinateur :
   ```bash
   # Mac/Linux
   ifconfig | grep "inet "
   
   # Windows
   ipconfig
   ```

2. Modifiez `ApiClient.kt` :
   ```kotlin
   private const val BASE_URL = "http://192.168.1.XXX:8000/"
   ```

3. Assurez-vous que votre téléphone et votre ordinateur sont sur le même WiFi

4. Désactivez temporairement le pare-feu si nécessaire

## 🔧 Dépannage

**L'app ne se connecte pas à l'API ?**
- Vérifiez que `php artisan serve` est actif
- Vérifiez l'URL dans `ApiClient.kt`
- Vérifiez les permissions INTERNET dans `AndroidManifest.xml`

**Erreur de base de données ?**
- Vérifiez que MySQL est démarré
- Vérifiez les identifiants dans `.env`
- Réinitialisez : `php artisan migrate:fresh --seed`

**Erreur de compilation Android ?**
- Synchronisez Gradle : File → Sync Project with Gradle Files
- Nettoyez le projet : Build → Clean Project
- Rebuild : Build → Rebuild Project

## 📚 Documentation complète

Voir `README.md` pour plus de détails.

