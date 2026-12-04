
package ca.uqo.pret;

import java.math.BigDecimal;
import java.net.URI;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prets")
public class PretController {

    private final ServicePret service;

    public PretController(ServicePret service) {
        this.service = service;
    }

    public record DemandePret(
        String materielId,
        String emprunteurId,
        int dureeJours
    ) {}

    @PostMapping
    public ResponseEntity<?> emprunter(
            @RequestBody DemandePret demande) {

        if (demande == null
                || demande.materielId() == null
                || demande.materielId().isBlank()
                || demande.emprunteurId() == null
                || demande.emprunteurId().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erreur", "Demande invalide"));
        }

        try {
            Pret pret = service.emprunter(
                demande.materielId(),
                demande.emprunteurId(),
                demande.dureeJours()
            );

            return ResponseEntity
                    .created(URI.create("/api/prets/" + pret.id()))
                    .body(pret);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("erreur", e.getMessage()));

        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();

        } catch (IllegalStateException e) {
            return ResponseEntity.status(409)
                    .body(Map.of("erreur", e.getMessage()));
        }
    }

    @PutMapping("/{id}/retour")
    public ResponseEntity<?> retourner(
            @PathVariable String id) {

        try {
            BigDecimal penalite = service.retourner(id);

            return ResponseEntity.ok(
                Map.of("penalite", penalite)
            );

        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();

        } catch (IllegalStateException e) {
            return ResponseEntity.status(409)
                    .body(Map.of("erreur", e.getMessage()));
        }
    }
}
