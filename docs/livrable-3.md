# Livrable 3 — Docker, PostgreSQL et déploiement

## Projet

- Cours : INF1763
- Projet : GestiTaches
- Dépôt : https://github.com/The1bain/GestiTaches
- Organisation : travail individuel autorisé par le professeur

## 1. Objectif

Ce livrable vise à mettre en place et à vérifier un environnement de déploiement reproductible avec Docker Compose et PostgreSQL.

Les vérifications portent sur le démarrage des services, l'accessibilité de l'application Web, le fonctionnement du backend, l'état des conteneurs et la persistance des données PostgreSQL.

## 2. Architecture Docker

L'environnement Docker Compose utilisé pour la démonstration comprend trois services :

- `web` : interface Web servie par Nginx, accessible sur le port 8080.
- `backend` : application Java Spring Boot, accessible sur le port 8081.
- `db` : base de données PostgreSQL 16.

Docker Compose permet de gérer les différents conteneurs à partir d'un même environnement.

Le démarrage de ces services ne garantit pas à lui seul que toutes les fonctionnalités de l'application communiquent correctement avec PostgreSQL.

## 3. Démarrage des services

Les services ont été démarrés avec Docker Compose.

Commandes utilisées :

```powershell
docker compose up -d
docker compose ps
```

Résultats observés :

- Le conteneur `gestitaches-web-1` est démarré.
- Le conteneur `gestitaches-backend-1` est démarré et présente un état `healthy`.
- Le conteneur `gestitaches-db-1` est démarré et présente un état `healthy`.
- L'application Web est accessible sur le port 8080.
- Le backend est accessible sur le port 8081.

Ces résultats confirment le fonctionnement de base de l'environnement Docker Compose.

## 4. Vérification de l'application Web

L'application est accessible dans un navigateur à l'adresse :

http://localhost:8080

Une requête HTTP a également été utilisée pour vérifier la réponse du serveur :

```powershell
Invoke-WebRequest http://localhost:8080 -UseBasicParsing | Select-Object StatusCode
```

Résultat obtenu :

```text
StatusCode
----------
200
```

Le code HTTP 200 confirme que le serveur Web répond correctement.

L'interface GestiTaches présente notamment un formulaire de création de tâches.

Toutefois, l'accessibilité de cette interface ne suffit pas à confirmer le fonctionnement de l'ensemble des fonctionnalités métier ni leur persistance en base de données.

## 5. Vérification du backend Spring Boot

Le backend est accessible à l'adresse :

http://localhost:8081

Son endpoint de santé a été consulté à l'adresse :

http://localhost:8081/actuator/health

Résultat observé :

```json
{
  "status": "UP"
}
```

Cette réponse confirme que le service backend répond à la requête de vérification.

Elle ne démontre pas à elle seule le bon fonctionnement de l'intégration avec PostgreSQL.

Les vérifications concernant la disponibilité réelle de la base de données et le fonctionnement complet de l'API REST restent distinctes de ce contrôle.

## 6. Vérification de PostgreSQL

Les journaux du conteneur PostgreSQL ont été consultés dans Docker Desktop.

Ils indiquent notamment :

```text
database system is ready to accept connections
```

Une requête SQL a également été exécutée avec succès depuis le conteneur `db` à l'aide de `psql` lors des tests du livrable.

Ces vérifications confirment le fonctionnement du serveur PostgreSQL et son accessibilité depuis son propre conteneur.

Elles ne prouvent pas, à elles seules, que toutes les opérations métier de GestiTaches utilisent correctement cette base.

## 7. Test de persistance des données

### 7.1 Création d'une donnée de test

Une table de test nommée `test_persistance_td` a été créée dans PostgreSQL.

Une ligne a ensuite été insérée :

```text
id | message
---+----------------------
1  | test_persistance_ok
```

Résultat de l'insertion :

```text
INSERT 0 1
```

### 7.2 Redémarrage des conteneurs

Les commandes suivantes ont été utilisées lors du test de persistance :

```powershell
docker compose down
docker compose up -d
docker compose ps
```

L'option `-v` n'a pas été utilisée afin de conserver les volumes de données.

### 7.3 Vérification après redémarrage

Après le redémarrage, une requête `SELECT` a été exécutée sur la table de test.

Résultat :

```text
id | message
---+----------------------
1  | test_persistance_ok
```

La donnée était toujours présente.

Ce résultat confirme la persistance de la donnée de test PostgreSQL après l'arrêt et le redémarrage des conteneurs.

### 7.4 Nettoyage

La table de test a ensuite été supprimée avec la commande :

```sql
DROP TABLE IF EXISTS public.test_persistance_td;
```

Résultat :

```text
DROP TABLE
```

Le nettoyage a été effectué avec succès.

## 8. Démonstration vidéo

Une vidéo de démonstration a été réalisée pour présenter le fonctionnement de l'environnement Docker Compose.

Elle montre :

- La vérification des services avec `docker compose ps`.
- L'ouverture de l'interface Web GestiTaches.
- La présentation du formulaire de création d'une tâche.
- La consultation de l'endpoint de santé du backend Spring Boot.
- La vérification du conteneur PostgreSQL et de ses journaux dans Docker Desktop.
- Le redémarrage des services avec `docker compose restart`.
- La vérification de leur état après redémarrage.

**Titre :** INF1763 — Livrable 3 — Démonstration Docker GestiTaches

**Durée :** environ 3 minutes.

**Lien YouTube :** https://youtu.be/kBQvaJ_KFMc

La vidéo présente les principales vérifications de fonctionnement des conteneurs. Le test de persistance PostgreSQL est documenté séparément dans la section 7.

## 9. Limites et vérifications restantes

Les vérifications réalisées confirment :

- Le démarrage des conteneurs Docker.
- Le fonctionnement du serveur PostgreSQL.
- L'accessibilité de l'application Web.
- La réponse de l'endpoint de santé du backend.
- La persistance d'une donnée de test PostgreSQL après redémarrage.
- Le redémarrage des services Docker Compose.
- La réalisation d'une vidéo de démonstration.

Certains éléments restent à vérifier :

- L'intégration complète de l'API REST avec PostgreSQL.
- La persistance des véritables données métier.
- Le fonctionnement complet des fonctionnalités de gestion des tâches.
- La vérification dynamique de la connexion PostgreSQL par le backend.
- La conformité de l'ensemble du déploiement aux exigences du sujet.

La création d'une tâche depuis l'interface Web ne constitue pas, à elle seule, une preuve de sauvegarde réussie dans PostgreSQL.

## 10. Conclusion

Les tests réalisés montrent que l'environnement Docker Compose de GestiTaches fonctionne pour les principaux services de l'application.

Le serveur Web est accessible, le backend Spring Boot répond à son endpoint de santé et PostgreSQL est opérationnel.

Le test SQL a également permis de vérifier la persistance d'une donnée après redémarrage des conteneurs.

La vidéo de démonstration présente les principales manipulations effectuées pour contrôler l'environnement.

Ces résultats valident une partie importante de l'infrastructure de déploiement. Des vérifications complémentaires restent nécessaires pour confirmer l'intégration complète des fonctionnalités métier avec la base de données.
