# 📱 Guide Complet - Application de Recherche d'Emploi

## 🎯 Ce qu'on a créé - Résumé Complet

### 1. **Application Android (Kotlin)** 📱

#### Structure de l'Application :
```
app/
├── src/main/java/com/example/jobsearch/
│   ├── data/                    # Gestion des données
│   │   ├── api/                 # Communication avec le serveur Laravel
│   │   │   ├── ApiClient.kt     # Configuration Retrofit
│   │   │   └── ApiService.kt    # Définition des endpoints API
│   │   ├── local/               # Base de données locale (Room)
│   │   │   ├── AppDatabase.kt   # Base de données Room
│   │   │   ├── JobDao.kt        # Accès aux offres d'emploi
│   │   │   ├── UserDao.kt       # Accès aux utilisateurs
│   │   │   └── ApplicationDao.kt # Accès aux candidatures
│   │   ├── model/               # Modèles de données
│   │   │   ├── User.kt          # Modèle utilisateur
│   │   │   ├── Job.kt           # Modèle offre d'emploi
│   │   │   └── JobApplication.kt # Modèle candidature
│   │   └── repository/          # Logique métier
│   │       ├── AuthRepository.kt    # Authentification
│   │       ├── JobRepository.kt     # Gestion des offres
│   │       └── ApplicationRepository.kt # Gestion des candidatures
│   ├── ui/                      # Interface utilisateur
│   │   ├── screen/              # Écrans de l'application
│   │   │   ├── LoginScreen.kt        # Écran de connexion
│   │   │   ├── RegisterScreen.kt     # Écran d'inscription
│   │   │   ├── HomeScreen.kt          # Liste des offres
│   │   │   ├── JobDetailScreen.kt     # Détails d'une offre
│   │   │   ├── ApplicationsScreen.kt  # Mes candidatures
│   │   │   └── ProfileScreen.kt       # Profil utilisateur
│   │   ├── viewmodel/           # Logique des écrans
│   │   │   ├── AuthViewModel.kt       # Logique authentification
│   │   │   ├── JobViewModel.kt        # Logique offres
│   │   │   └── ApplicationViewModel.kt # Logique candidatures
│   │   └── navigation/          # Navigation entre écrans
│   │       └── NavGraph.kt      # Configuration navigation
│   └── MainActivity.kt          # Point d'entrée de l'application
```

#### Fonctionnalités Créées :

1. **Authentification** 🔐
   - Inscription (nom, email, mot de passe, téléphone)
   - Connexion (email, mot de passe)
   - Déconnexion
   - Stockage du token d'authentification

2. **Gestion des Offres d'Emploi** 💼
   - Liste de toutes les offres
   - Recherche par mots-clés
   - Filtrage par localisation et type
   - Détails d'une offre (description, salaire, exigences)
   - Stockage local pour fonctionner hors ligne

3. **Candidatures** 📝
   - Postuler à une offre
   - Voir toutes ses candidatures
   - Statut des candidatures (en attente, acceptée, refusée)

4. **Profil Utilisateur** 👤
   - Voir ses informations
   - Déconnexion

### 2. **Backend Laravel (API)** 🖥️

#### Structure du Backend :
```
backend/
├── app/
│   ├── Http/Controllers/Api/
│   │   ├── AuthController.php      # Authentification
│   │   ├── UserController.php     # Gestion utilisateur
│   │   ├── JobController.php      # Gestion offres
│   │   └── ApplicationController.php # Gestion candidatures
│   └── Models/
│       ├── User.php               # Modèle utilisateur
│       ├── Job.php                # Modèle offre
│       └── JobApplication.php     # Modèle candidature
├── database/migrations/
│   ├── create_users_table.php
│   ├── create_jobs_table.php
│   ├── create_job_applications_table.php
│   └── create_personal_access_tokens_table.php
└── routes/api.php                 # Routes API
```

#### API Endpoints Créés :

**Authentification :**
- `POST /api/register` - Inscription
- `POST /api/login` - Connexion
- `POST /api/logout` - Déconnexion

**Utilisateur :**
- `GET /api/user` - Obtenir l'utilisateur actuel
- `PUT /api/user` - Mettre à jour l'utilisateur

**Offres d'emploi :**
- `GET /api/jobs` - Liste des offres (avec filtres)
- `GET /api/jobs/{id}` - Détails d'une offre

**Candidatures :**
- `GET /api/applications` - Liste des candidatures
- `POST /api/applications` - Créer une candidature
- `GET /api/applications/{id}` - Détails d'une candidature

### 3. **Base de Données MySQL** 🗄️

**Tables créées :**
- `users` - Utilisateurs
- `jobs` - Offres d'emploi
- `job_applications` - Candidatures
- `personal_access_tokens` - Tokens d'authentification

### 4. **Technologies Utilisées** 🛠️

**Android :**
- Kotlin (langage de programmation)
- Jetpack Compose (interface utilisateur moderne)
- Room (base de données locale)
- Retrofit (communication API)
- Coroutines (programmation asynchrone)
- Navigation Compose (navigation entre écrans)
- ViewModel (architecture MVVM)

**Backend :**
- Laravel 10 (framework PHP)
- Laravel Sanctum (authentification)
- MySQL (base de données)

---

## 🚀 Comment Exécuter l'Application dans Android Studio

### Étape 1 : Synchroniser le Projet

1. **Ouvrez Android Studio**
2. **Ouvrez le projet** JobSearch
3. Si vous voyez "Gradle files have changed", cliquez sur **"Sync Now"**
   - Ou : **File** → **Sync Project with Gradle Files**
4. **Attendez** que la synchronisation se termine (2-5 minutes la première fois)

### Étape 2 : Configurer l'Émulateur Android

#### Option A : Créer un Nouvel Émulateur

1. Cliquez sur l'icône **Device Manager** (icône de téléphone) dans la barre latérale droite
2. Cliquez sur **"Create Device"**
3. Choisissez un appareil (ex: **Pixel 5**)
4. Cliquez sur **"Next"**
5. Choisissez une version Android (ex: **API 33** ou **API 34**)
   - Si nécessaire, cliquez sur **"Download"** pour télécharger l'image système
6. Cliquez sur **"Next"** puis **"Finish"**

#### Option B : Utiliser un Appareil Physique

1. Activez le **Mode Développeur** sur votre téléphone Android :
   - Allez dans **Paramètres** → **À propos du téléphone**
   - Appuyez 7 fois sur **"Numéro de build"**
2. Activez **Débogage USB** :
   - **Paramètres** → **Options pour les développeurs** → **Débogage USB**
3. Connectez votre téléphone à l'ordinateur via USB
4. Autorisez le débogage USB quand demandé

### Étape 3 : Lancer l'Application

1. **Sélectionnez l'appareil** en haut à droite (émulateur ou appareil physique)
2. Cliquez sur le bouton **▶️ (Run)** vert en haut
   - Ou : **Run** → **Run 'app'**
   - Ou : Appuyez sur **Shift + F10** (Windows/Linux) ou **Ctrl + R** (Mac)

3. **Attendez** que l'application compile et se lance (1-2 minutes la première fois)

### Étape 4 : Voir l'Application

L'application s'ouvrira automatiquement sur l'émulateur ou votre appareil !

---

## 👀 Comment Voir l'Application dans Android Studio

### 1. **Vue Design (Preview)** 🎨

Pour voir les écrans sans lancer l'application :

1. **Ouvrez un fichier d'écran** (ex: `LoginScreen.kt`)
2. Cherchez le bouton **"Split"** ou **"Design"** en haut à droite de l'éditeur
3. Vous verrez un aperçu de l'écran à côté du code

**Note :** Cette fonctionnalité fonctionne mieux avec des écrans simples.

### 2. **Vue Logcat** 📋

Pour voir les logs et déboguer :

1. En bas de l'écran, cliquez sur l'onglet **"Logcat"**
2. Vous verrez tous les messages de l'application
3. Filtrez par tag ou niveau (Error, Warning, Info)

### 3. **Vue Layout Inspector** 🔍

Pour inspecter la structure de l'interface :

1. Lancez l'application
2. **Tools** → **Layout Inspector**
3. Sélectionnez votre application
4. Vous verrez la hiérarchie des composants

### 4. **Vue Database Inspector** 🗄️

Pour voir la base de données Room :

1. Lancez l'application
2. **App Inspection** (onglet en bas)
3. Sélectionnez **Database Inspector**
4. Vous verrez toutes les tables et données

### 5. **Vue Network Inspector** 🌐

Pour voir les appels API :

1. Lancez l'application
2. **App Inspection** → **Network Inspector**
3. Vous verrez toutes les requêtes HTTP vers le serveur Laravel

---

## 📱 Tester l'Application

### 1. **Sans Backend (Mode Hors Ligne)**

L'application peut fonctionner avec les données locales stockées dans Room, mais certaines fonctionnalités nécessitent le backend.

### 2. **Avec Backend (Recommandé)**

#### Démarrer le Backend Laravel :

1. Ouvrez un **terminal**
2. Allez dans le dossier backend :
   ```bash
   cd backend
   ```
3. Installez les dépendances (si pas déjà fait) :
   ```bash
   composer install
   ```
4. Configurez `.env` (si pas déjà fait) :
   ```bash
   cp .env.example .env
   php artisan key:generate
   ```
5. Configurez la base de données dans `.env`
6. Exécutez les migrations :
   ```bash
   php artisan migrate
   php artisan db:seed
   ```
7. Démarrez le serveur :
   ```bash
   php artisan serve
   ```

Le serveur sera sur `http://localhost:8000`

#### Configurer l'URL dans l'Application :

1. Ouvrez `app/src/main/java/com/example/jobsearch/data/api/ApiClient.kt`
2. Vérifiez l'URL :
   - Pour l'émulateur : `http://10.0.2.2:8000/` (déjà configuré)
   - Pour un appareil physique : `http://VOTRE_IP:8000/`

### 3. **Compte de Test**

Après avoir exécuté `php artisan db:seed`, vous pouvez vous connecter avec :
- **Email :** `test@example.com`
- **Mot de passe :** `password`

---

## 🎯 Workflow Complet

### Pour Développer :

1. **Ouvrez Android Studio**
2. **Synchronisez** le projet (si nécessaire)
3. **Modifiez le code** dans les fichiers
4. **Lancez l'application** (bouton ▶️)
5. **Testez** les fonctionnalités
6. **Vérifiez les logs** dans Logcat si problème

### Pour Déboguer :

1. **Placez des breakpoints** (clic gauche sur la ligne de code)
2. **Lancez en mode Debug** (icône 🐛 au lieu de ▶️)
3. L'application s'arrêtera aux breakpoints
4. **Inspectez les variables** dans le panneau Debug

---

## 📚 Fichiers Importants à Connaître

### Pour l'Application Android :

- `MainActivity.kt` - Point d'entrée
- `build.gradle.kts` - Dépendances et configuration
- `AndroidManifest.xml` - Permissions et configuration de l'app
- `ApiClient.kt` - Configuration de l'API

### Pour le Backend :

- `routes/api.php` - Toutes les routes API
- `.env` - Configuration (base de données, etc.)
- `database/migrations/` - Structure de la base de données

---

## ⚠️ Problèmes Courants

### L'application ne se lance pas :
- Vérifiez que l'émulateur/appareil est sélectionné
- Vérifiez les erreurs dans le panneau "Build Output"
- Nettoyez le projet : **Build** → **Clean Project**

### Erreurs "Unresolved reference" :
- Synchronisez le projet : **File** → **Sync Project with Gradle Files**

### L'application ne se connecte pas au backend :
- Vérifiez que le serveur Laravel est démarré
- Vérifiez l'URL dans `ApiClient.kt`
- Vérifiez les permissions Internet dans `AndroidManifest.xml`

---

## 🎉 Félicitations !

Vous avez maintenant une application complète de recherche d'emploi avec :
- ✅ Interface utilisateur moderne (Jetpack Compose)
- ✅ Authentification
- ✅ Communication avec une API Laravel
- ✅ Base de données locale (Room)
- ✅ Architecture propre (MVVM)

**Bon développement !** 🚀

