
package ca.uqo.pret;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class MaterielControllerTest {

    private MaterielRepository repository;
    private MaterielController controller;

    @BeforeEach
    void setUp() {
        repository = mock(MaterielRepository.class);
        controller = new MaterielController(repository);
    }

    @Test
    void doitListerLesMateriels() {
        when(repository.trouverTous()).thenReturn(List.of());

        List<Materiel> resultat = controller.listerMateriels();

        assertNotNull(resultat);
        assertTrue(resultat.isEmpty());
        verify(repository).trouverTous();
    }

    @Test
    void doitRetourner404SiMaterielInexistant() {
        when(repository.trouverParId("inconnu"))
                .thenReturn(Optional.empty());

        ResponseEntity<Materiel> resultat =
                controller.obtenirMateriel("inconnu");

        assertEquals(HttpStatus.NOT_FOUND, resultat.getStatusCode());
    }

    @Test
    void doitRetournerUnMaterielExistant() {
        Materiel materiel = mock(Materiel.class);

        when(repository.trouverParId("M1"))
                .thenReturn(Optional.of(materiel));

        ResponseEntity<Materiel> resultat =
                controller.obtenirMateriel("M1");

        assertEquals(HttpStatus.OK, resultat.getStatusCode());
        assertSame(materiel, resultat.getBody());
    }

    @Test
    void doitAjouterUnMaterielValide() {
        MaterielController.NouveauMateriel demande =
                new MaterielController.NouveauMateriel(
                        "M2", "Projecteur");

        when(repository.trouverParId("M2"))
                .thenReturn(Optional.empty());

        ResponseEntity<?> resultat =
                controller.ajouterMateriel(demande);

        assertEquals(HttpStatus.CREATED, resultat.getStatusCode());
        verify(repository).sauvegarder(any(Materiel.class));
    }

    @Test
    void doitRefuserUnMaterielDejaExistant() {
        MaterielController.NouveauMateriel demande =
                new MaterielController.NouveauMateriel(
                        "M1", "Ordinateur");

        when(repository.trouverParId("M1"))
                .thenReturn(Optional.of(
                        new Materiel("M1", "Ordinateur")));

        ResponseEntity<?> resultat =
                controller.ajouterMateriel(demande);

        assertEquals(HttpStatus.CONFLICT, resultat.getStatusCode());
        verify(repository, never())
                .sauvegarder(any(Materiel.class));
    }

    @Test
    void doitRefuserUnMaterielSansNom() {
        MaterielController.NouveauMateriel demande =
                new MaterielController.NouveauMateriel("M3", "");

        ResponseEntity<?> resultat =
                controller.ajouterMateriel(demande);

        assertEquals(HttpStatus.BAD_REQUEST, resultat.getStatusCode());
        verify(repository, never())
                .sauvegarder(any(Materiel.class));
    }

    @Test
    void doitModifierUnMaterielExistant() {
        Materiel ancien = new Materiel("M1", "Ancien nom");

        when(repository.trouverParId("M1"))
                .thenReturn(Optional.of(ancien));

        var demande =
                new MaterielController.ModificationMateriel(
                        "Nouveau nom");

        ResponseEntity<?> resultat =
                controller.modifierMateriel("M1", demande);

        assertEquals(HttpStatus.OK, resultat.getStatusCode());

        var capture = org.mockito.ArgumentCaptor
                .forClass(Materiel.class);

        verify(repository).sauvegarder(capture.capture());

        assertEquals("M1", capture.getValue().getId());
        assertEquals("Nouveau nom", capture.getValue().getNom());
        assertEquals(Statut.DISPONIBLE,
                capture.getValue().getStatut());
    }

    @Test
    void doitRefuserModificationMaterielInexistant() {
        when(repository.trouverParId("M99"))
                .thenReturn(Optional.empty());

        var demande =
                new MaterielController.ModificationMateriel(
                        "Nouveau nom");

        ResponseEntity<?> resultat =
                controller.modifierMateriel("M99", demande);

        assertEquals(HttpStatus.NOT_FOUND, resultat.getStatusCode());

        verify(repository, never())
                .sauvegarder(any(Materiel.class));
    }

    @Test
    void doitSupprimerUnMaterielDisponible() {
        Materiel materiel = new Materiel("M1", "Ordinateur");

        when(repository.trouverParId("M1"))
                .thenReturn(Optional.of(materiel));

        ResponseEntity<?> resultat =
                controller.supprimerMateriel("M1");

        assertEquals(HttpStatus.NO_CONTENT, resultat.getStatusCode());
        verify(repository).supprimerParId("M1");
    }

    @Test
    void doitRefuserSuppressionMaterielEmprunte() {
        Materiel materiel = new Materiel("M1", "Ordinateur");
        materiel.setStatut(Statut.EMPRUNTE);

        when(repository.trouverParId("M1"))
                .thenReturn(Optional.of(materiel));

        ResponseEntity<?> resultat =
                controller.supprimerMateriel("M1");

        assertEquals(HttpStatus.CONFLICT, resultat.getStatusCode());

        verify(repository, never())
                .supprimerParId(anyString());
    }

    @Test
    void doitRefuserSuppressionMaterielEnReparation() {
        Materiel materiel = new Materiel("M2", "Projecteur");
        materiel.setStatut(Statut.EN_REPARATION);

        when(repository.trouverParId("M2"))
                .thenReturn(Optional.of(materiel));

        ResponseEntity<?> resultat =
                controller.supprimerMateriel("M2");

        assertEquals(HttpStatus.CONFLICT, resultat.getStatusCode());

        verify(repository, never())
                .supprimerParId(anyString());
    }
}
