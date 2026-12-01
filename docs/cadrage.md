
# Document de cadrage — GestiTaches / PrêtMatériel

**Cours :** INF1763
**Projet de session :** PrêtMatériel
**Dépôt :** https://github.com/The1bain/GestiTaches
**Organisation :** Projet individuel autorisé par le professeur
**Méthode :** Kanban avec GitHub Flow

## 1. Vision du projet

Le projet GestiTaches vise à mettre en pratique les méthodes
professionnelles de développement logiciel à travers une
application web de gestion de tâches et un module Java
de gestion de prêts de matériel.

La partie PrêtMatériel répond au besoin d'un service
(bibliothèque, laboratoire ou département) qui souhaite
suivre ses équipements, enregistrer les emprunts et les retours,
contrôler la disponibilité et signaler les retards.

L'objectif est également de disposer d'un projet versionné,
testé automatiquement, documenté et préparé pour
une livraison reproductible.

## 2. Périmètre du projet

### Fonctionnalités visées

Le périmètre fonctionnel du sujet PrêtMatériel comprend :

- Ajouter, consulter, modifier et retirer du matériel.
- Vérifier la disponibilité des équipements.
- Enregistrer les emprunts et les retours.
- Gérer les informations des emprunteurs.
- Filtrer les équipements par catégorie ou disponibilité.
- Consulter les prêts en retard.

Le dépôt comporte également une interface web de gestion
de tâches, avec un formulaire de création et une liste de tâches.

### Périmètre technique

Le projet comprend :

- Un frontend web utilisant HTML, JavaScript et npm.
- Un module Java de gestion des prêts.
- Des tests automatisés avec JUnit et Mockito.
- Une mesure de couverture avec JaCoCo.
- Un pipeline CI utilisant GitHub Actions.
- Une configuration Docker et Docker Compose.
- Une configuration PostgreSQL.
- Une gestion des dépendances avec Dependabot.
- Une génération de SBOM avec CycloneDX.

### Éléments non couverts ou à confirmer

La connexion complète du frontend et du service Java
à PostgreSQL n'a pas encore été démontrée.

Les fonctionnalités exposées par une API REST et leur
persistance réelle doivent être vérifiées.

Les fonctionnalités avancées telles que les réservations
et les rappels automatiques ne sont pas considérées comme
livrées sans vérification supplémentaire.

## 3. Choix techniques et justifications

| Technologie | Utilisation et justification |
|---|---|
| Java 17 | Implémentation et test des règles métier |
| Maven | Gestion des dépendances et compilation reproductible |
| JUnit 5 | Tests unitaires automatisés |
| Mockito | Isolation des dépendances dans les tests |
| JaCoCo | Mesure de la couverture du code |
| HTML / JavaScript | Interface web légère |
| Node.js / npm | Gestion des dépendances et tests frontend |
| ESLint | Vérification de la qualité du code JavaScript |
| Git / GitHub | Historique, branches et Pull Requests |
| GitHub Actions | Automatisation des vérifications |
| Docker Compose | Orchestration des conteneurs |
| PostgreSQL | Base relationnelle prévue pour les données |
| CycloneDX | Inventaire des dépendances Maven |
| Dependabot | Surveillance des dépendances |

Ces outils ont été retenus pour faciliter la maintenance,
les tests, la traçabilité et l'automatisation des livraisons.

## 4. Organisation du travail

### Mode de réalisation

Le projet est réalisé individuellement avec l'autorisation
du professeur.

Les responsabilités de planification, de développement,
de tests, de suivi et de documentation sont assumées
par une seule personne.

Les vérifications personnelles ne constituent pas des
revues de code indépendantes.

### Méthode agile

La méthode retenue est Kanban.

Le travail est organisé à l'aide des issues GitHub,
avec des statuts permettant de distinguer les tâches
à réaliser, en cours et terminées.

Les priorités sont réévaluées au fur et à mesure
de l'avancement du projet.

Kanban ne nécessite pas de sprints de durée fixe.
Le suivi s'effectue de manière continue, avec des
points réguliers sur les tâches, les blocages et
les résultats obtenus.

### Stratégie de branchement

La stratégie choisie est GitHub Flow :

1. Créer une issue pour identifier le travail.
2. Créer une branche dédiée (`feature/`, `fix/` ou `docs/`).
3. Réaliser les modifications et les tests.
4. Publier la branche sur GitHub.
5. Créer une Pull Request vers `main`.
6. Vérifier les contrôles automatisés.
7. Fusionner la Pull Request si les critères sont respectés.

Cette organisation conserve un historique traçable,
y compris dans le cadre d'un projet individuel.

## 5. Definition of Ready et Definition of Done

### Definition of Ready (DoR)

Une tâche est prête à être développée lorsque :

- Le besoin est clairement décrit.
- La priorité est définie.
- Les critères d'acceptation sont vérifiables.
- Les dépendances et contraintes sont identifiées.
- Le résultat attendu est suffisamment précis.

### Definition of Done (DoD)

Une tâche est considérée comme terminée lorsque :

- Le comportement demandé est implémenté.
- Les tests pertinents sont exécutés.
- Les contrôles automatisés requis réussissent.
- Les changements sont documentés si nécessaire.
- Aucun secret n'est ajouté au dépôt.
- La modification est intégrée dans `main` par Pull Request.
- L'issue associée est mise à jour ou fermée.

Une fonctionnalité non testée ou non intégrée
dans l'application n'est pas déclarée terminée.

## 6. Risques principaux et mesures préventives

### Risque 1 — Difficulté d'intégration applicative

**Risque :** le frontend, le module Java et PostgreSQL
peuvent fonctionner séparément sans communiquer correctement.

**Prévention :** prévoir des tests d'intégration,
documenter les interfaces et vérifier les échanges
entre les composants.

### Risque 2 — Régression du code

**Risque :** une modification peut introduire une erreur
dans les règles de gestion des prêts.

**Prévention :** utiliser JUnit, Mockito, JaCoCo
et les contrôles GitHub Actions avant chaque fusion.

### Risque 3 — Exposition de secrets

**Risque :** des mots de passe ou identifiants peuvent
être publiés accidentellement dans Git.

**Prévention :** exclure `.env`, utiliser `.env.example`,
configurer la protection des secrets et vérifier
les changements avant leur publication.

### Risque 4 — Dépendances vulnérables

**Risque :** certaines bibliothèques peuvent contenir
des vulnérabilités de sécurité.

**Prévention :** utiliser Dependabot, analyser les alertes
et mettre à jour les dépendances concernées.

L'issue #41 suit notamment une vulnérabilité modérée
dans la dépendance `minimatch`.

### Risque 5 — Retard dans la documentation

**Risque :** les livrables peuvent être incomplets malgré
un développement technique avancé.

**Prévention :** maintenir une liste de vérification,
mettre à jour la documentation et préparer
les fichiers de remise progressivement.

## 7. Conclusion

Ce cadrage présente la vision, le périmètre, les choix
techniques et l'organisation du projet GestiTaches.

Le projet s'appuie sur GitHub Flow, des tests automatisés,
l'intégration continue et une documentation structurée.

Les fonctionnalités qui restent à vérifier ne sont pas
présentées comme entièrement livrées.

Les limitations identifiées sont suivies dans GitHub Issues
afin de préparer les prochaines améliorations.
