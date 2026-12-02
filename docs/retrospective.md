
# Rétrospective — Projet de session GestiTaches

## 1. Présentation

Le projet GestiTaches a permis de mettre en pratique plusieurs
notions du cours INF1763 : gestion agile, GitHub Flow, tests
automatisés, intégration continue, conteneurisation, sécurité
et préparation d'une Release Candidate.

Le projet a été réalisé individuellement avec l'autorisation
du professeur. Les tâches de développement, de vérification
et de documentation ont donc été effectuées par une seule personne.

## 2. Ce qui a bien fonctionné

### Organisation du travail

L'utilisation de GitHub a permis de structurer le développement
à travers les branches, les issues et les Pull Requests.

Les modifications ont été intégrées progressivement dans main,
ce qui a facilité leur suivi et leur vérification.

### Tests et intégration continue

Les tests Maven ont permis de vérifier les règles métier
de gestion des prêts.

Le pipeline GitHub Actions a automatisé les vérifications
et la publication des rapports JaCoCo et du SBOM CycloneDX.

### Documentation

Le README, le CHANGELOG et le fichier RELEASE.md ont permis
de documenter l'évolution du projet, les fonctionnalités
réalisées et les limitations connues.

## 3. Ce qui aurait pu être fait autrement

### Architecture de l'application

Une meilleure intégration entre le frontend, le service Java
et PostgreSQL aurait permis de disposer plus tôt d'une application
fonctionnelle de bout en bout.

### Planification

Certaines vérifications de sécurité et de documentation
ont été réalisées tardivement.

Il aurait été préférable de préparer les documents de livraison
dès les premières étapes du projet.

### Gestion des versions

Plusieurs Release Candidates ont été nécessaires pour aligner
les versions Maven, les tags Git et les corrections documentaires.

Une procédure de publication définie dès le départ aurait
permis d'éviter ces ajustements.

## 4. Dette technique connue

### Endpoint de santé — Issue #39

L'endpoint de santé est actuellement statique.

Amélioration prévue : créer un endpoint dynamique capable
de détecter l'indisponibilité de PostgreSQL.

### Journalisation JSON — Issue #40

Les événements JSON sont vérifiés pendant les tests Maven,
mais ne sont pas encore intégrés au service déployé.

Amélioration prévue : intégrer la journalisation structurée
dans l'application en fonctionnement.

### Dépendance minimatch — Issue #41

Une vulnérabilité modérée a été identifiée par Dependabot.

Amélioration prévue : mettre à jour la dépendance concernée
et vérifier la résolution de l'alerte.

### Intégration applicative

Le frontend et le service Java doivent être mieux intégrés
à la base de données pour permettre une utilisation complète
du système de gestion des prêts.

## 5. Enseignements retenus

Ce projet a montré l'importance de ne pas se limiter
au fonctionnement du code.

Les tests, la sécurité, la documentation et la reproductibilité
du déploiement sont également essentiels.

L'utilisation des branches et des Pull Requests facilite
le suivi des changements, même dans un projet individuel.

## 6. Conclusion

Le projet GestiTaches a permis de réaliser plusieurs étapes
d'un cycle de développement logiciel professionnel.

La Release Candidate publiée constitue une base de travail
documentée et testée.

Les limitations restantes ont été identifiées et enregistrées
dans GitHub Issues afin de guider les améliorations futures.
