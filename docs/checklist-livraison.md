# Checklist de livraison — Projet de session INF1763

## Livrable 4 — Release Candidate

**Version demandée :** `v1.0.0-rc.1`
**Version supplémentaire publiée :** `v1.0.0-rc.3`

Cette checklist reprend les exigences de l'annexe B du document officiel du projet de session PrêtMatériel.

Elle distingue les vérifications réussies, les validations partielles et les points restant à confirmer.

## Vérifications

- [ ] **Le pipeline de `main` est vert sur le commit tagué `v1.0.0-rc.1`.**
  Les pipelines des dernières Pull Requests ont réussi, notamment la PR #52 et celle du healthcheck. Le contrôle du commit associé au tag `v1.0.0-rc.1` reste à confirmer.

- [ ] **Un clone neuf démarre avec une seule commande documentée.**
  La commande `docker compose up -d --build` fonctionne dans l'environnement local. Un test depuis un clone propre reste à effectuer.

- [x] **Les données persistent dans PostgreSQL.**
  La persistance des équipements et des prêts a été vérifiée. Les données sont conservées dans le volume Docker `db-data`. Un test spécifique après `docker compose down` puis `up` reste à confirmer.

- [x] **Le backend dispose d'un endpoint de santé fonctionnel.**
  Spring Boot Actuator fournit `/actuator/health` sur le port `8081`. La réponse HTTP 200 avec le statut `UP` a été confirmée. Les trois services Docker Compose (`db`, `web` et `backend`) ont été déclarés `healthy`.

- [ ] **Les journaux sont structurés et ne contiennent aucun secret.**
  Les journaux JSON Nginx et Spring Boot ont été vérifiés. Les événements de création et de retour des prêts sont enregistrés dans le backend déployé. Une recherche ciblée n'a pas révélé les mots de passe examinés, mais un audit exhaustif reste à effectuer.

- [ ] **Aucun secret dans l'historique Git (scan de secrets vert).**
  La commande `git log --all -- .env` n'a trouvé aucun commit contenant ce fichier. Un scan automatisé de l'ensemble de l'historique Git reste à confirmer.

- [ ] **Aucune vulnérabilité critique non justifiée dans les dépendances.**
  GitHub signale trois alertes de sécurité (une critique et deux modérées). Elles doivent être examinées, corrigées ou justifiées avant de valider cette exigence. L'issue #41 concerne notamment une vulnérabilité `minimatch`.

- [ ] **Le SBOM est joint à la Release.**
  CycloneDX génère les inventaires `bom.xml` et `bom.json`. Leur génération Maven est réussie. Leur présence comme fichiers joints directement à la Release reste à confirmer.

- [x] **CHANGELOG.md et notes de version disponibles.**
  Les documents de version sont présents dans le dépôt. Leur cohérence avec les dernières corrections doit être vérifiée avant la remise.

- [ ] **README.md relu par un autre membre.**
  Le projet est réalisé individuellement avec l'autorisation du professeur. Le README a été actualisé et fusionné dans `main`, mais aucune relecture indépendante n'est attestée. Une adaptation de cette exigence au travail individuel reste à confirmer.

- [ ] **Toutes les stories Must sont fermées et les issues restantes sont étiquetées pour une prochaine version.**
  La vérification finale du backlog GitHub Projects reste à effectuer.

## Validations techniques complémentaires

- [x] API REST de gestion des équipements opérationnelle.
- [x] API REST de création et de retour des prêts opérationnelle.
- [x] Persistance PostgreSQL des équipements et des prêts vérifiée.
- [x] Backend Spring Boot intégré dans Docker Compose.
- [x] Trois services Docker opérationnels avec healthchecks.
- [x] Journalisation structurée JSON configurée dans Nginx et Spring Boot.
- [x] Tests JUnit et Mockito réussis.
- [x] Tests d'intégration PostgreSQL réussis.
- [x] Contrôle de couverture JaCoCo réussi.
- [x] Vérification Maven complète : `BUILD SUCCESS`.
- [x] Génération du SBOM CycloneDX réussie.
- [x] Pipeline GitHub Actions réussi pour la PR #52.
- [x] README final actualisé et intégré à `main`.
- [x] Branche locale `main` synchronisée avec `origin/main`.

## Limitations connues

- **Issue #39 :** le backend dispose désormais d'un healthcheck réel grâce à Spring Boot Actuator. Le frontend Nginx utilise toujours un endpoint statique pour vérifier sa disponibilité HTTP.
- **Issue #40 :** la journalisation JSON a été intégrée au backend déployé. La vérification exhaustive de l'absence de secrets reste à effectuer.
- **Issue #41 :** les alertes de vulnérabilité des dépendances restent à examiner.
- **Frontend GestiTaches :** les fonctionnalités dynamiques complètes de gestion des tâches ne sont pas toutes considérées comme livrées.
- **Release Candidate :** le rattachement direct du SBOM et certaines vérifications de remise restent à confirmer.

## Conclusion

La Release Candidate du projet GestiTaches / PrêtMatériel a été publiée sur GitHub.

Les fonctionnalités principales du backend, la persistance PostgreSQL, la journalisation JSON, les tests automatisés et les contrôles de santé ont été validés.

Les vérifications confirmées sont indiquées par `[x]`. Les éléments non cochés correspondent aux exigences qui nécessitent encore une validation ou une justification.

Cette checklist documente l'état actuel du projet dans le cadre du travail individuel autorisé par le professeur.