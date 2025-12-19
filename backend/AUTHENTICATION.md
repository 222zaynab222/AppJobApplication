# Guide d'Authentification API

## Comment fonctionne l'authentification

L'application utilise **Laravel Sanctum** pour l'authentification par token.

### Flux d'authentification

1. **Inscription** (`POST /api/register`)
   - L'utilisateur s'inscrit avec nom, email, mot de passe
   - Le serveur retourne un token d'authentification
   - L'application stocke le token localement

2. **Connexion** (`POST /api/login`)
   - L'utilisateur se connecte avec email et mot de passe
   - Le serveur retourne un token d'authentification
   - L'application stocke le token localement

3. **Requêtes authentifiées**
   - Toutes les requêtes nécessitant une authentification incluent le header :
     ```
     Authorization: Bearer {token}
     ```

4. **Déconnexion** (`POST /api/logout`)
   - Le token est supprimé côté serveur
   - L'application supprime le token localement

## Format des tokens

Le token est une chaîne de caractères générée par Sanctum. Exemple :
```
1|abcdefghijklmnopqrstuvwxyz1234567890
```

## Utilisation dans l'application Android

L'application Android gère automatiquement les tokens :

1. **Stockage** : Le token est stocké dans la base de données Room avec l'utilisateur
2. **Envoi** : Toutes les requêtes API incluent automatiquement le header `Authorization: Bearer {token}`
3. **Gestion** : Le token est supprimé lors de la déconnexion

## Endpoints publics (sans authentification)

- `POST /api/register` - Inscription
- `POST /api/login` - Connexion

## Endpoints protégés (nécessitent authentification)

Tous les autres endpoints nécessitent le header `Authorization: Bearer {token}` :

- `POST /api/logout`
- `GET /api/user`
- `PUT /api/user`
- `GET /api/jobs`
- `GET /api/jobs/{id}`
- `GET /api/applications`
- `POST /api/applications`
- `GET /api/applications/{id}`

## Erreurs d'authentification

Si le token est invalide ou expiré, l'API retourne :
```json
{
    "message": "Unauthenticated."
}
```

Dans ce cas, l'application doit rediriger l'utilisateur vers l'écran de connexion.

## Sécurité

- Les tokens sont stockés de manière sécurisée dans Room
- Les mots de passe sont hashés avec bcrypt
- Les tokens peuvent être révoqués à tout moment
- Les tokens n'expirent pas par défaut (configurable dans `config/sanctum.php`)

