
package ca.uqo.pret;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/materiels")
public class MaterielController {

    private final MaterielRepository repository;

    public MaterielController(MaterielRepository repository) {
        this.repository = repository;
    }

    // M2 : Lister les équipements
    @GetMapping
    public List<Materiel> listerMateriels() {
        return repository.trouverTous();
    }

    // M2 : Consulter un équipement
    @GetMapping("/{id}")
    public ResponseEntity<Materiel> obtenirMateriel(
            @PathVariable String id) {

        return repository.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public record NouveauMateriel(String id, String nom) {}

    // M1 : Ajouter un équipement
    @PostMapping
    public ResponseEntity<?> ajouterMateriel(
            @RequestBody NouveauMateriel demande) {

        if (demande == null
                || demande.id() == null
                || demande.id().isBlank()
                || demande.nom() == null
                || demande.nom().isBlank()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("erreur",
                            "Identifiant et nom obligatoires"));
        }

        String id = demande.id().trim();
        String nom = demande.nom().trim();

        if (repository.trouverParId(id).isPresent()) {
            return ResponseEntity.status(409)
                    .body(Map.of("erreur",
                            "Ce materiel existe deja"));
        }

        Materiel materiel = new Materiel(id, nom);
        repository.sauvegarder(materiel);

        return ResponseEntity
                .created(URI.create("/api/materiels/" + id))
                .body(Map.of(
                        "id", id,
                        "nom", nom,
                        "statut", materiel.getStatut().name()
                ));
    }

    public record ModificationMateriel(String nom) {}

    // M5 : Modifier le nom d'un équipement
    @PutMapping("/{id}")
    public ResponseEntity<?> modifierMateriel(
            @PathVariable String id,
            @RequestBody ModificationMateriel demande) {

        if (demande == null
                || demande.nom() == null
                || demande.nom().isBlank()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("erreur", "Nom obligatoire"));
        }

        return repository.trouverParId(id)
                .<ResponseEntity<?>>map(ancien -> {

                    Materiel nouveau = new Materiel(
                            ancien.getId(),
                            demande.nom().trim()
                    );

                    // Conserver le statut existant
                    nouveau.setStatut(ancien.getStatut());

                    repository.sauvegarder(nouveau);

                    return ResponseEntity.ok(nouveau);
                })
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }

    // M5 : Supprimer un équipement
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerMateriel(
            @PathVariable String id) {

        return repository.trouverParId(id)
                .<ResponseEntity<?>>map(materiel -> {

                    if (materiel.getStatut() != Statut.DISPONIBLE) {
                        return ResponseEntity.status(409)
                                .body(Map.of("erreur",
                                        "Suppression impossible : materiel indisponible"));
                    }

                    repository.supprimerParId(id);

                    return ResponseEntity.noContent().build();
                })
                .orElseGet(() ->
                        ResponseEntity.notFound().build());
    }
}
