GestiTaches
1. Présentation du projet
GestiTaches est un projet de session INF1763 réalisé individuellement avec l'autorisation du professeur.

Le projet comprend une application web de gestion de tâches personnelles ainsi qu'un module Java de gestion des prêts de matériel, nommé PrêtMatériel.

Le développement utilise GitHub Flow, des tests automatisés, une intégration continue GitHub Actions, Docker et des outils de qualité logicielle.
Application GestiTaches
L'application vise à permettre aux utilisateurs de :

Créer des tâches avec un titre, une description et une échéance.
Consulter leurs tâches.
Modifier et supprimer des tâches.
Marquer des tâches comme terminées.
Filtrer et rechercher des tâches.
Le frontend HTML et JavaScript permet désormais de créer, afficher, modifier, supprimer et terminer des tâches, d’en consulter les détails, de les filtrer par statut et de les rechercher par titre. Ces fonctionnalités ont été intégrées dans main via les Pull Requests #61, #62, #63, #64, #65, #66, #67 et #70. Les données des tâches sont conservées dans localStorage, sur le navigateur utilisé ; le frontend de gestion des tâches n’est pas relié à la base PostgreSQL.
Module PrêtMatériel
Le module PrêtMatériel comprend :

La gestion des équipements.
La consultation et la modification des équipements.
La suppression contrôlée des équipements.
Une logique métier de prêt et de retour.
Une API REST Spring Boot.
Une base PostgreSQL pour les équipements et les prêts.
Des tests unitaires et des tests d'intégration.
Les API REST de gestion des équipements, de création de prêt et de retour de prêt ont été développées et vérifiées. La persistance PostgreSQL des prêts et la journalisation métier JSON ont été validées dans Docker Compose.
2. Organisation individuelle
Le projet est réalisé individuellement, avec l'autorisation du professeur.

Responsable unique : The1bain

Responsabilités :

Gestion du dépôt GitHub.
Gestion des branches et des Pull Requests.
Développement frontend et backend.
Configuration des tests automatisés.
Gestion des issues et du backlog.
Configuration Docker et PostgreSQL.
Intégration continue.
Documentation et livraison.
Les vérifications sont réalisées personnellement et ne constituent pas des revues indépendantes.
3. Stratégie GitHub Flow
Le développement utilise GitHub Flow.

La branche main contient les modifications intégrées.

Les nouvelles fonctionnalités sont développées sur des branches séparées puis intégrées au moyen de Pull Requests.
Convention de nommage
main : branche principale.
feature/nom-court : nouvelle fonctionnalité.
fix/nom-court : correction.
docs/nom-court : documentation.
test/nom-court : tests automatisés.
Le workflow comprend :

Création d'une issue.
Création d'une branche.
Développement et tests.
Commit et push.
Création d'une Pull Request.
Vérification du pipeline CI.
Fusion dans main.
Cette organisation permet de conserver une traçabilité des changements.
4. Technologies utilisées
Frontend
HTML
JavaScript
Node.js
npm
ESLint
EditorConfig
Backend Java
Java 17
Spring Boot 3
Maven
API REST
JDBC
Base de données
PostgreSQL 16
Pilote JDBC PostgreSQL
Stockage persistant Docker
Qualité et tests
JUnit 5
Mockito
Maven Surefire
Maven Failsafe
JaCoCo
CycloneDX
GitHub Actions
Dependabot
Infrastructure
Docker
Docker Compose
Nginx
Git et GitHub
5. TD2 — Build et tests JavaScript
Prérequis
Node.js et npm
GNU Make
Git
Installation
Depuis la racine :

npm install
Construction
make build
Cette commande :

Installe les dépendances.
Exécute build.js.
Génère dist/index.html à partir de frontend/index.html.
Dans l'environnement Windows du TD2, le Makefile utilise npm.cmd ci.

Artefact vérifié lors du TD2 :

Chemin : dist/index.html
Taille mesurée : 1 019 octets.
Tests JavaScript
make test
Résultats documentés du TD2 :

3 tests exécutés.
3 tests réussis.
0 échec.
ESLint sans erreur après correction.
Les tests vérifient :

L'existence du fichier HTML.
La présence du formulaire de création.
La présence de la section de liste des tâches.
Nettoyage
make clean
Qualité du code
EditorConfig assure l'uniformité du formatage.

ESLint vérifie le code JavaScript.

Une variable inutilisée a été ajoutée temporairement pour démontrer la règle no-unused-vars.

Après suppression de cette variable, ESLint n'a plus signalé d'erreur.
Audit npm
Résultats documentés lors du TD2 :

Aucune vulnérabilité détectée dans les dépendances de production.
Trois vulnérabilités modérées dans les dépendances de développement.
Ces résultats sont historiques et ne constituent pas un nouvel audit.
6. TD2 — Portée et backlog
L'application GestiTaches possède huit fonctionnalités planifiées et intégrées dans main.
Priorité	Fonctionnalité	Issue	Sprint
Haute	Créer une tâche	#5	Sprint 1
Haute	Afficher les tâches	#6	Sprint 1
Haute	Modifier une tâche	#9	Sprint 1
P1	Consulter les détails	#10	Sprint 1
P2	Marquer comme terminée	#7	Sprint 2
P2	Supprimer une tâche	#8	Sprint 2
P2	Filtrer par statut	#11	Sprint 2
P2	Rechercher par titre	#12	Sprint 2


Sprint 1
Créer une tâche.
Afficher les tâches.
Modifier une tâche.
Consulter les détails.
Sprint 2
Terminer une tâche.
Supprimer une tâche.
Filtrer les tâches.
Rechercher par titre.
Finaliser les tests et la documentation.
Gestion du backlog
Les issues sont organisées dans GitHub Projects.

Elles comprennent notamment :

Description.
User story.
Critères d'acceptation.
Priorité.
Solution technique proposée.
Responsable.
Sprint.
Statut.
Fonctionnalités exclues
Authentification.
Gestion d'équipes.
Notifications automatiques.
Application mobile native.
Synchronisation avec un calendrier externe.
Limites du frontend
Les tests JavaScript actuels documentés vérifient la structure HTML.

Les huit fonctionnalités du backlog (#5 à #12) ont été développées et leurs issues clôturées. Le frontend utilise localStorage pour conserver les données dans le navigateur, indépendamment du module Java PrêtMatériel et de PostgreSQL. Les tests JavaScript historiques ci-dessus vérifient surtout la structure HTML ; ils ne prouvent pas, à eux seuls, la couverture automatisée de tous les scénarios fonctionnels.
7. Historique GitHub
TD2
Pull Requests fusionnées :

PR #18 : build, tests et qualité du code.
PR #19 : amélioration du Makefile.
Documentation du projet de session
La PR #45 a ajouté les documents de suivi, de cadrage et de vérification du projet.
API REST et PostgreSQL
La Pull Request #46 :

feat: ajouter API REST et persistance PostgreSQL

a été fusionnée dans main.

Elle comprend notamment :

Les opérations REST de gestion des équipements.
Le dépôt JDBC PostgreSQL.
Les tests JUnit et Mockito.
Les tests d'intégration PostgreSQL.
La configuration CI PostgreSQL.
Les rapports JaCoCo et CycloneDX.
Lien :

https://github.com/The1bain/GestiTaches/pull/46
Journalisation JSON et API des prêts
PR #50 : configuration des journaux HTTP JSON de Nginx.
PR #51 : activation des journaux JSON de Spring Boot.
PR #52 : intégration de l'API REST des prêts, persistance PostgreSQL, Docker Compose et 14 nouveaux tests automatisés.
La PR #52 a été fusionnée dans main après réussite du contrôle GitHub Actions « Tests Maven et JaCoCo ».

https://github.com/The1bain/GestiTaches/pull/50
https://github.com/The1bain/GestiTaches/pull/51
https://github.com/The1bain/GestiTaches/pull/52
8. Module PrêtMatériel
Objectif
PrêtMatériel permet de gérer les équipements et les opérations de prêt.
Modèle de matériel
Un matériel possède :

Un identifiant.
Un nom.
Un statut.
Les statuts possibles sont :

Statut	Signification
DISPONIBLE	Matériel disponible
EMPRUNTE	Matériel emprunté
EN_REPARATION	Matériel en réparation
Service métier
Le projet comprend ServicePret.java, chargé notamment des opérations d'emprunt et de retour.

Des tests unitaires et des tests d’intégration vérifient les règles métier et la persistance.
Gestion des équipements
L'API permet :

L'ajout d'un équipement.
La consultation des équipements.
La consultation par identifiant.
La modification du nom.
La suppression contrôlée.
Un matériel emprunté ou en réparation ne peut pas être supprimé par l'API.
9. API REST Spring Boot
Configuration
Application :

PretMaterielApplication.java

Contrôleur :

MaterielController.java et PretController.java

Port configuré par défaut :

8081

URL de base :

http://localhost:8081/api/materiels et http://localhost:8081/api/prets
Endpoints
Méthode	Endpoint	Fonction
GET	/api/materiels	Lister les équipements
GET	/api/materiels/{id}	Consulter un équipement
POST	/api/materiels	Ajouter un équipement
PUT	/api/materiels/{id}	Modifier un équipement
DELETE	/api/materiels/{id}	Supprimer un équipement
POST	/api/prets	Créer un prêt
PUT	/api/prets/{id}/retour	Enregistrer le retour d'un prêt et calculer la pénalité
Principaux codes HTTP
Code	Signification
200	Requête réussie
201	Équipement créé
204	Suppression réussie
400	Données invalides
404	Équipement introuvable
409	Conflit métier
Exemple POST
Requête :

{
"id": "M100",
"nom": "Ordinateur Lenovo"
}
Réponse attendue :

{
"id": "M100",
"nom": "Ordinateur Lenovo",
"statut": "DISPONIBLE"
}
Exemple PUT
Endpoint :

PUT /api/materiels/M100

Corps :

{
"nom": "Ordinateur Lenovo ThinkPad"
}
Exemple de création de prêt
Endpoint : POST /api/prets

{
"materielId": "TEST-PRET-001",
"emprunteurId": "ETUDIANT-TEST",
"dureeJours": 7
}
Le service renvoie un prêt contenant un identifiant, le matériel, l'emprunteur, les dates de début et d'échéance, et une date de retour initialement nulle.

Retour d'un prêt
Endpoint : PUT /api/prets/{id}/retour

Un retour réussi renseigne la date de retour en base et renvoie notamment la pénalité calculée. Un retour réalisé avant l'échéance a été testé avec une pénalité de 0,00.
Suppression
Endpoint :

DELETE /api/materiels/M100

La suppression est autorisée uniquement si le matériel est disponible.

Les contrôles reposent actuellement sur le statut de l'équipement.
10. Persistance PostgreSQL
Infrastructure
La base de données utilise PostgreSQL 16.

Le service Docker Compose est nommé :

db

Les données PostgreSQL sont conservées dans le volume :

db-data
Table materiels
La table comprend :

Colonne	Type
id	VARCHAR(100)
nom	VARCHAR(255)
statut	VARCHAR(30)
L'identifiant est la clé primaire.

Le statut est limité à :

DISPONIBLE
EMPRUNTE
EN_REPARATION
Dépôt JDBC
Classe :

PostgresMaterielRepository.java

Cette classe implémente MaterielRepository.

Les opérations SQL permettent :

La recherche par identifiant.
La sauvegarde.
La liste des équipements.
La suppression.
L'enregistrement utilise INSERT ... ON CONFLICT DO UPDATE.
Persistance vérifiée
L'équipement suivant a été enregistré dans PostgreSQL :

ID     : M100
Nom    : Ordinateur Lenovo
Statut : DISPONIBLE
Après redémarrage de Spring Boot, il a été retrouvé par l'API REST.

Cela confirme la persistance des équipements indépendamment du processus Java.
Table prets
La table PostgreSQL des prêts contient les champs id, materiel_id, emprunteur_id, debut, echeance et retour. L'identifiant id est la clé primaire. La colonne retour peut être nulle tant que le prêt est actif.

La classe PostgresPretRepository.java implémente PretRepository et gère la sauvegarde, la recherche par identifiant et la consultation des prêts actifs par emprunteur.
État actuel de la persistance
La persistance PostgreSQL des équipements et des prêts est opérationnelle.

Les opérations de création et de retour des prêts sont accessibles via l'API REST Spring Boot :

POST /api/prets : créer un prêt.
PUT /api/prets/{id}/retour : enregistrer le retour d'un prêt.
Les données sont conservées dans PostgreSQL grâce au volume persistant Docker db-data.

Les tests unitaires et d'intégration, ainsi que la vérification complète Maven et JaCoCo, ont réussi (BUILD SUCCESS).

Les événements de création et de retour des prêts sont enregistrés dans les journaux JSON du backend.

Ces fonctionnalités ont été intégrées à la branche principale main via la Pull Request #52.
11. Configuration Spring Boot
Fichier :

src/main/resources/application.properties

Les paramètres de connexion utilisent des variables d'environnement :

spring.application.name=pretmateriel

server.port=${SERVER_PORT:8081}

spring.datasource.url=${SPRING_DATASOURCE_URL}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}

spring.datasource.driver-class-name=org.postgresql.Driver
logging.structured.format.console=logstash
Les identifiants réels PostgreSQL ne doivent pas être inscrits dans le dépôt Git.

Le fichier .env local est ignoré par Git.
12. Docker et exécution locale
Prérequis
Docker Desktop
Docker Compose
Git
Services Docker Compose
Le fichier compose.yml définit trois services :

db : PostgreSQL 16, avec le volume persistant db-data.
web : frontend servi par Nginx sur http://localhost:8080.
backend : application Spring Boot construite avec Dockerfile.backend, accessible sur http://localhost:8081.
Le backend reçoit les paramètres JDBC par variables d'environnement. Le service db doit être en bonne santé avant son démarrage.

Démarrer l'infrastructure Docker
Depuis la racine :

docker compose up -d --build
Vérifier les conteneurs
docker compose ps
Application web
Adresse :

http://localhost:8080

Le service web Docker fournit le frontend.
API Spring Boot
Adresse :

http://localhost:8081/api/materiels

L'API Spring Boot est exécutée par le service backend de Docker Compose. Elle est distincte du service web Nginx, mais les deux services appartiennent au même déploiement Compose. Le routage Nginx vers /api/ n'est pas validé comme fonctionnalité livrée.

Son démarrage nécessite :

Une connexion PostgreSQL accessible.
Les paramètres JDBC.
L'accès au réseau Docker de PostgreSQL.
Consulter les journaux Docker
docker compose logs
Journaux JSON Spring Boot :
docker compose logs backend
Journaux HTTP Nginx :
docker compose logs web
Arrêter l'infrastructure
docker compose down
Ne pas utiliser docker compose down -v si les données PostgreSQL doivent être conservées.

Pour davantage de détails, consulter DOCKER.md.
13. Tests Java et Maven
Tests unitaires
Les tests utilisent :

JUnit 5
Mockito
Maven Surefire
Classes de test :

ServicePretTest.java
MaterielControllerTest.java
PostgresMaterielRepositoryTest.java
PretControllerTest.java (6 tests)
PostgresPretRepositoryTest.java (6 tests)
PretConfigurationTest.java (2 tests)
Les tests couvrent notamment :

Les règles d'emprunt et de retour.
La consultation des équipements.
L'ajout et la modification.
Les refus de suppression.
Les opérations JDBC avec un dépôt simulé.
Les réponses REST aux créations, retours et erreurs métier des prêts.
Le mapping JDBC des prêts et la configuration de leurs dépendances.
Tests d'intégration
Les tests d'intégration sont exécutés avec Maven Failsafe.

Classes présentes :

ServicePretIT.java
PostgresMaterielRepositoryIT.java
PostgresPretRepositoryIT.java
Le test PostgreSQL vérifie :

La sauvegarde d'un équipement.
Sa récupération.
La mise à jour de son nom et de son statut.
Sa présence dans la liste.
Sa suppression.
La confirmation de son absence.
Les données créées par le test sont isolées au moyen d'un identifiant unique et supprimées à la fin.
Exécuter les tests unitaires
mvn clean test
Vérification complète
mvn clean verify
La vérification complète comprend :

Compilation.
Tests unitaires.
Tests d'intégration.
Couverture JaCoCo.
Génération du SBOM.
Le test d'intégration PostgreSQL nécessite une base disponible et les variables SPRING_DATASOURCE_*.
Résultats validés
Lors de la phase finale du développement :

Les tests historiques ont été conservés et complétés.
14 nouveaux tests unitaires ont été ajoutés pour PretController, PostgresPretRepository et PretConfiguration ; les 14 ont réussi.
Les tests d'intégration PostgreSQL ont été exécutés avec succès lors de la validation finale.
La commande Maven verify a produit BUILD SUCCESS avec une base PostgreSQL disponible et les variables d'environnement nécessaires.
Le contrôle GitHub Actions de la PR #52 (« Tests Maven et JaCoCo ») a réussi.
Le nombre exact de tests total doit être relevé dans les rapports Maven de la dernière exécution.
14. Couverture JaCoCo
Le projet utilise JaCoCo pour mesurer la couverture des tests Java.

Seuils configurés :

Indicateur	Minimum
Couverture des lignes	80 %
Couverture des branches	70 %
Après l'ajout initial de la persistance JDBC, la couverture des lignes était descendue à 75 %.

Des tests supplémentaires ont été créés pour PostgresMaterielRepository.

La vérification Maven complète a ensuite réussi sans abaisser les seuils JaCoCo. Après les ajouts de la PR #52, le contrôle JaCoCo a de nouveau réussi ; le pourcentage exact du dernier rapport peut être consulté dans le fichier HTML généré.
Rapport
Le rapport HTML est disponible après exécution de Maven :

target/site/jacoco/index.html
15. GitHub Actions
Le pipeline CI est défini dans :

.github/workflows/ci.yml

Il est déclenché sur :

Les pushes vers main.
Les Pull Requests ciblant main.
Environnement CI
Ubuntu
Java 17
Maven
PostgreSQL 16
Vérifications
Récupération du dépôt.
Installation de Java 17.
Démarrage de PostgreSQL.
Création de la table materiels.
Exécution de mvn clean verify.
Publication du rapport JaCoCo.
Publication du SBOM CycloneDX.
La base PostgreSQL utilisée par GitHub Actions est temporaire et indépendante de la base locale.

Le job conserve le nom :

Tests Maven et JaCoCo

Ce nom correspond au contrôle attendu par la configuration GitHub.

Le pipeline a réussi lors des Pull Requests #46 et #52. Les dernières vérifications de la PR #52 sont passées avant fusion dans main. Les captures des PR #61 à #70 montrent également des contrôles CI réussis sur les changements frontend.
16. CycloneDX et Dependabot
CycloneDX
Le plugin CycloneDX génère les inventaires de composants logiciels.

Artefacts Maven :

target/bom.json
target/bom.xml
Ces fichiers peuvent être publiés dans les artefacts GitHub Actions.

Le dossier sbom/ contient également les inventaires conservés dans le cadre des travaux précédents.
Dependabot
Dependabot surveille les dépendances associées à :

Maven
npm
Docker
Les alertes de sécurité doivent être consultées et traitées séparément. L’alerte minimatch associée à l’issue #41 est marquée « Fixed » dans Dependabot, avec une correction liée à la PR #56.
17. TD5 — Release Candidate
Version
La documentation historique du TD5 concernait :

v1.0.0-rc.1

Le projet Maven utilise maintenant :

1.0.0-rc.3
Vérification de santé
Endpoint documenté pour le frontend Docker :

http://localhost:8080/actuator/health

Réponse :

{
"status": "UP"
}
Cette réponse était statique lors du TD5 et ne validait pas PostgreSQL.
Tests historiques TD5
15 tests Java réussis.
Journalisation JSON des prêts vérifiée.
Configuration de Dependabot.
Production des inventaires CycloneDX.
Documentation TD5
RELEASE.md
CHANGELOG.md
DOCKER.md
Les résultats ci-dessus représentent l'état du TD5 au moment de sa réalisation.
18. Documentation du projet de session
Le dossier docs/ contient les documents de cadrage, de suivi et de livraison.

Documents :

cadrage.md
livrable-2.md
livrable-3.md
checklist-livraison.md
retrospective.md
utilisation-ia.md
Le dossier docs/captures/ contient les captures des pipelines CI réussi et échoué.

Les documents historiques peuvent contenir des limitations qui ont été corrigées depuis leur rédaction.
19. État actuel et limitations
Fonctionnalités vérifiées
API REST de gestion des équipements.
Opérations GET, POST, PUT et DELETE.
Gestion des trois statuts d'équipements.
Persistance PostgreSQL.
Conservation des équipements après redémarrage.
Tests JUnit et Mockito.
Tests d'intégration JDBC/PostgreSQL.
Vérification JaCoCo.
Génération CycloneDX.
Intégration GitHub Actions.
Fusion des Pull Requests #46, #50, #51 et #52.
API REST de création et de retour des prêts.
Persistance PostgreSQL des prêts et équipements.
Déploiement du backend Spring Boot avec Docker Compose.
Journalisation JSON des événements métier de prêt et de retour.
14 nouveaux tests unitaires et validation Maven BUILD SUCCESS.
Fonctionnalités frontend intégrées
Création, affichage, modification et suppression de tâches.
Marquage des tâches terminées et persistance locale après actualisation.
Consultation des détails, filtrage par statut et recherche par titre.
Pull Requests #61, #62, #63, #64, #65, #66, #67 et #70 fusionnées dans main.
Les 11 issues visibles du dépôt sont clôturées.
Fonctionnalités restantes ou à compléter
Connexion éventuelle du frontend GestiTaches à une API de stockage centralisée (actuellement localStorage).
Vérifications HTTP supplémentaires des cas limites et des comportements de sécurité.
Audit exhaustif de l'absence de secrets dans tous les journaux et leurs messages d'erreur.
Intégration éventuelle d'un proxy /api/ dans Nginx pour unifier frontend et backend.
Validation finale des exigences de remise du cours et suivi continu des nouvelles alertes Dependabot. L’alerte minimatch concernée par l’issue #41 a été signalée « Fixed » après la PR #56.
Le projet distingue les fonctionnalités vérifiées des fonctionnalités encore en développement.
20. Liens utiles
Dépôt
https://github.com/The1bain/GestiTaches
Backlog
https://github.com/users/The1bain/projects/1/views/2
Pull Requests
TD2 — PR #18 :
https://github.com/The1bain/GestiTaches/pull/18

TD2 — PR #19 :
https://github.com/The1bain/GestiTaches/pull/19

Documentation du projet — PR #45 :
https://github.com/The1bain/GestiTaches/pull/45

API REST des équipements et PostgreSQL — PR #46 :
https://github.com/The1bain/GestiTaches/pull/46

Journaux JSON Nginx — PR #50 :
https://github.com/The1bain/GestiTaches/pull/50

Journaux JSON Spring Boot — PR #51 :
https://github.com/The1bain/GestiTaches/pull/51

API REST des prêts et déploiement backend — PR #52 :
https://github.com/The1bain/GestiTaches/pull/52

Fonctionnalités frontend — PR #61 à #67 et #70 :
https://github.com/The1bain/GestiTaches/pull/61
https://github.com/The1bain/GestiTaches/pull/62
https://github.com/The1bain/GestiTaches/pull/63
https://github.com/The1bain/GestiTaches/pull/64
https://github.com/The1bain/GestiTaches/pull/65
https://github.com/The1bain/GestiTaches/pull/66
https://github.com/The1bain/GestiTaches/pull/67
https://github.com/The1bain/GestiTaches/pull/70
21. Conclusion
GestiTaches a permis de mettre en pratique la gestion de projet logiciel avec GitHub, la planification des fonctionnalités, les Pull Requests, le développement Java et les tests automatisés.

Le module PrêtMatériel dispose d’une API REST Spring Boot pour les équipements et les opérations de création et de retour des prêts, avec une persistance PostgreSQL pour les deux domaines.

Les vérifications locales, les tests automatisés et la CI de la PR #52 ont confirmé le bon fonctionnement des opérations principales développées.

La démarche repose également sur l'intégration continue, la mesure de couverture, la gestion des dépendances et la documentation des limites.

Les huit fonctionnalités prévues de GestiTaches ont été intégrées et les issues correspondantes clôturées. Le stockage local du frontend demeure distinct de la persistance PostgreSQL du module PrêtMatériel. Les éventuelles évolutions et validations complémentaires sont documentées séparément.
