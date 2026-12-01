
# Checklist de livraison — Projet de session INF1763

## Livrable 4 — Release Candidate

Version demandée : v1.0.0-rc.1
Version supplémentaire publiée : v1.0.0-rc.3

Cette checklist reprend les exigences de l'annexe B
du document officiel du projet de session PrêtMatériel.

## Vérifications

- [ ] Le pipeline de main est vert sur le commit tagué
      v1.0.0-rc.1.
      À confirmer sur GitHub Actions.

- [ ] Un clone neuf démarre avec une seule commande documentée.
      Test depuis un clone propre à confirmer.

- [ ] Les données persistent après docker compose down puis up.
      Test de persistance à confirmer.

- [ ] /health répond 200 et sert de healthcheck dans compose.yml.
      L'endpoint actuellement documenté est statique.
      Voir issue #39.

- [ ] Les journaux sont structurés et ne contiennent aucun secret.
      Les logs JSON ont été vérifiés pendant les tests Maven,
      mais pas dans l'application déployée.
      Voir issue #40.

- [ ] Aucun secret dans l'historique Git (scan de secrets vert).
      La commande git log --all -- .env n'a trouvé aucun commit.
      Un scan automatisé dans la CI reste à confirmer.

- [x] Aucune vulnérabilité critique non justifiée dans
      les dépendances lors de la dernière vérification.
      Une alerte modérée minimatch est suivie dans l'issue #41.

- [ ] Le SBOM est joint à la Release.
      Le SBOM a été publié comme artefact GitHub Actions,
      mais pas directement joint aux fichiers de la Release.

- [x] CHANGELOG.md et notes de version à jour.

- [ ] README.md relu par un autre membre.
      Travail individuel autorisé par le professeur.
      Relecture indépendante non confirmée.

- [ ] Toutes les stories Must sont fermées et les issues
      restantes étiquetées pour une prochaine version.
      Vérification du backlog à effectuer.

## Limitations connues

- #39 : endpoint de santé statique.
- #40 : logs JSON non intégrés au service déployé.
- #41 : vulnérabilité modérée minimatch.

## Conclusion

La Release Candidate a été publiée sur GitHub.

Les vérifications confirmées sont indiquées par [x].

Les points non cochés correspondent aux vérifications
restantes ou aux limitations actuellement documentées.

Cette checklist sera actualisée après les dernières
vérifications du projet de session.
