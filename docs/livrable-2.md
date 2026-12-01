
# Livrable 2 — Intégration continue et tests

## Projet

- Cours : INF1763
- Projet : GestiTaches / PrêtMatériel
- Dépôt : https://github.com/The1bain/GestiTaches
- Organisation : travail individuel autorisé par le professeur

## 1. Objectif

Ce livrable vise à automatiser la vérification du code afin de détecter les erreurs avant leur intégration dans la branche principale.

GitHub Actions est utilisé pour exécuter les tests Maven, vérifier la couverture JaCoCo et publier les rapports.

## 2. Tests automatisés

Les tests Java sont exécutés avec Maven, JUnit 5 et Mockito.

Ils vérifient notamment les règles métier du service de gestion des prêts.

Lors des vérifications précédentes, 15 tests Maven ont réussi sans échec.

Le frontend possède également des tests JavaScript exécutables avec npm.

Trois tests frontend ont été vérifiés avec succès, sans échec. ESLint a également été exécuté sans erreur.

## 3. Intégration continue

Le fichier `.github/workflows/ci.yml` configure le pipeline GitHub Actions.

Le workflow est déclenché lors :
- D'un push vers `main`.
- De l'ouverture ou de la mise à jour d'une Pull Request ciblant `main`.

Le pipeline utilise Java 17 et Maven.

Il exécute les tests et les vérifications de couverture avec la commande :

```bash
mvn -B verify
```

Le rapport JaCoCo est publié comme artefact GitHub Actions sous le nom `rapport-jacoco`.

Le pipeline publie également le SBOM CycloneDX sous le nom `sbom`.

## 4. Preuve d'un pipeline réussi

**Workflow :** CI - Tests et couverture #47

**Pull Request associée :** #44

**Branche :** main

**Résultat :** SUCCESS

**Durée totale :** 26 secondes

**Artefacts générés :**
- `rapport-jacoco` : 76,1 Ko.
- `sbom` : 2,19 Ko.

**Lien du pipeline :**

https://github.com/The1bain/GestiTaches/actions/runs/46095940447

### Capture du pipeline réussi

![Pipeline CI réussi — Run 47](captures/pipeline-reussi.png)

## 5. Preuve d'un pipeline échoué

**Workflow :** CI - Tests et couverture #3

**Pull Request associée :** #22

**Branche :** test/td3-ci-echec

**Résultat :** FAILURE

**Tests exécutés :** 16

**Tests réussis :** 15

**Échecs :** 1

**Erreurs :** 0

Le test `testEchecVolontaireCI()` contenait une assertion volontairement incorrecte :

```java
assertEquals(10, 20);
```

JUnit a signalé :

```text
expected: <10> but was: <20>
```

Maven a terminé avec `BUILD FAILURE` et le processus s'est arrêté avec le code de sortie 1.

**Lien du pipeline échoué :**

https://github.com/The1bain/GestiTaches/actions/runs/44195034169

**Lien de la Pull Request #22 :**

https://github.com/The1bain/GestiTaches/pull/22

### Capture du pipeline échoué

![Pipeline CI échoué — Run 3](captures/pipeline-echoue.png)

## 6. Explication de l'échec en cinq lignes

1. Un test JUnit volontairement incorrect a été ajouté pour vérifier le fonctionnement du pipeline CI.
2. Ce test attendait la valeur 10, mais obtenait 20.
3. JUnit a détecté cette différence et signalé un échec du test.
4. Maven a interrompu la vérification avec `BUILD FAILURE` et le code de sortie 1.
5. La Pull Request #22 a été fermée sans fusion, puis le test a été corrigé et le pipeline a réussi.

## 7. Limites et vérifications restantes

Les captures confirment l'exécution des tests Maven et le fonctionnement de GitHub Actions.

Les éléments suivants restent à vérifier par rapport aux exigences complètes du projet de session :

- Présence d'au moins trois tests d'intégration API/base de données.
- Organisation des jobs CI parallèles.
- Respect des seuils de couverture exigés.
- Validation complète des fonctionnalités métier.

Ces éléments ne sont pas considérés comme validés sans vérification supplémentaire.

## 8. Conclusion

Le pipeline CI de GestiTaches permet de détecter les échecs des tests Maven et de valider les modifications correctes.

La démonstration volontaire de la Pull Request #22 a permis de constater le comportement du pipeline lorsqu'une assertion JUnit échoue.

Le pipeline réussi #47 confirme le fonctionnement des vérifications automatisées et la publication des artefacts JaCoCo et CycloneDX.

Les résultats sont documentés et accompagnés des captures d'écran correspondantes.
