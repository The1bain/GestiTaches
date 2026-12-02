
# Livrable 3 — Docker, PostgreSQL et déploiement

## Projet

- Cours : INF1763
- Projet : GestiTaches / PrêtMatériel
- Dépôt : https://github.com/The1bain/GestiTaches
- Organisation : travail individuel autorisé par le professeur

## 1. Objectif

Ce livrable vise à préparer un environnement de déploiement
reproductible avec Docker Compose et PostgreSQL.

Les vérifications portent sur le démarrage des services,
l'accessibilité de l'application Web, l'état des conteneurs
et la persistance des données.

## 2. Architecture Docker

Le fichier `compose.yml` définit deux services :

- `db` : base de données PostgreSQL 16.
- `web` : application Web servie par Nginx.

La configuration Docker permet de démarrer les services
et d'exposer l'interface Web sur le port 8080.

La présence de ces deux services ne garantit pas à elle seule
la communication entre l'application Web et PostgreSQL.

## 3. Démarrage des services

Les services ont été démarrés avec Docker Compose.

Commandes utilisées :

```powershell
docker compose up -d
docker compose ps
```

Résultats observés :

- Le conteneur `gestitaches-db-1` est démarré.
- PostgreSQL indique un état `healthy`.
- Le conteneur `gestitaches-web-1` est démarré.
- L'application Web est exposée sur le port 8080.

## 4. Vérification de l'application Web

La commande suivante a été exécutée :

```powershell
Invoke-WebRequest http://localhost:8080 -UseBasicParsing | Select-Object StatusCode
```

Résultat obtenu :

```text
StatusCode
----------
200
```

Le code HTTP 200 confirme que le serveur Web répond
correctement à cette requête.

Il ne démontre pas à lui seul le fonctionnement
des fonctionnalités métier.

## 5. Vérification de l'endpoint de santé

Commande utilisée :

```powershell
Invoke-RestMethod http://localhost:8080/actuator/health
```

Résultat :

```text
status
------
UP
```

L'endpoint de santé répond correctement.

Cependant, il s'agit actuellement d'un fichier JSON
statique servi par Nginx.

Il ne vérifie pas la disponibilité réelle de PostgreSQL.

Cette limitation est documentée dans l'issue GitHub #39.

## 6. Vérification de PostgreSQL

Les journaux PostgreSQL ont confirmé que le serveur
était prêt à accepter des connexions.

Une requête SQL a également été exécutée avec succès
depuis le conteneur `db` à l'aide de `psql`.

Cette vérification confirme l'accessibilité de PostgreSQL
depuis son propre conteneur.

## 7. Test de persistance des données

### 7.1 Création d'une donnée de test

Une table temporaire nommée `test_persistance_td`
a été créée dans PostgreSQL.

Une ligne a ensuite été insérée :

```text
id | message
---+----------------------
1  | test_persistance_ok
```

L'insertion a retourné :

```text
INSERT 0 1
```

### 7.2 Redémarrage des conteneurs

Les commandes suivantes ont été exécutées :

```powershell
docker compose down
docker compose up -d
docker compose ps
```

L'option `-v` n'a pas été utilisée afin de conserver
les volumes de données.

### 7.3 Vérification après redémarrage

Après le redémarrage, une requête SELECT
a été exécutée sur la table de test.

Résultat :

```text
id | message
---+----------------------
1  | test_persistance_ok
```

La donnée était toujours présente.

Ce résultat confirme la persistance de cette donnée
PostgreSQL après l'arrêt et le redémarrage
des conteneurs Docker Compose.

### 7.4 Nettoyage

La table temporaire a ensuite été supprimée.

Commande SQL :

```sql
DROP TABLE IF EXISTS public.test_persistance_td;
```

Résultat :

```text
DROP TABLE
```

Le nettoyage a été effectué avec succès.

## 8. Limites et vérifications restantes

Les vérifications réalisées confirment :

- Le démarrage des conteneurs Docker.
- Le fonctionnement du serveur PostgreSQL.
- L'accessibilité de l'application Web.
- La réponse de l'endpoint de santé.
- La persistance d'une donnée PostgreSQL après redémarrage.

Les éléments suivants restent à vérifier :

- L'intégration complète de l'API REST avec PostgreSQL.
- La persistance des véritables données métier.
- Le fonctionnement des opérations de prêt et de retour.
- Un endpoint de santé dynamique.
- La conformité du déploiement à toutes les exigences du sujet.
- La vidéo de démonstration demandée pour le livrable 3.

## 9. Conclusion

Les tests réalisés montrent que l'environnement Docker Compose
de GestiTaches démarre correctement.

PostgreSQL est opérationnel et les données de test
persistent après le redémarrage des conteneurs.

Le serveur Web répond avec le code HTTP 200
et l'endpoint de santé retourne UP.

Ces résultats valident une partie de l'infrastructure
de déploiement.

Le fonctionnement complet de l'application PrêtMatériel
nécessite encore des vérifications d'intégration.
