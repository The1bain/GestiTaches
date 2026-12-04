
package ca.uqo.pret;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class PretControllerTest {

    private ServicePret service;
    private PretController controller;

    @BeforeEach
    void setUp() {
        service = mock(ServicePret.class);
        controller = new PretController(service);
    }

    @Test
    void doitCreerUnPret() {
        Pret pret = new Pret(
            "P1", "M1", "E1",
            LocalDate.of(2026, 12, 4),
            LocalDate.of(2026, 12, 11),
            null
        );

        when(service.emprunter("M1", "E1", 7))
            .thenReturn(pret);

        var demande =
            new PretController.DemandePret("M1", "E1", 7);

        ResponseEntity<?> resultat =
            controller.emprunter(demande);

        assertEquals(HttpStatus.CREATED,
                     resultat.getStatusCode());
        assertSame(pret, resultat.getBody());
        verify(service).emprunter("M1", "E1", 7);
    }

    @Test
    void doitRefuserUneDemandeInvalide() {
        var demande =
            new PretController.DemandePret("", "E1", 7);

        ResponseEntity<?> resultat =
            controller.emprunter(demande);

        assertEquals(HttpStatus.BAD_REQUEST,
                     resultat.getStatusCode());
        verifyNoInteractions(service);
    }

    @Test
    void doitRetourner404SiMaterielIntrouvable() {
        when(service.emprunter("M0", "E1", 7))
            .thenThrow(new NoSuchElementException());

        var demande =
            new PretController.DemandePret("M0", "E1", 7);

        ResponseEntity<?> resultat =
            controller.emprunter(demande);

        assertEquals(HttpStatus.NOT_FOUND,
                     resultat.getStatusCode());
    }

    @Test
    void doitRetournerUnPret() {
        when(service.retourner("P1"))
            .thenReturn(BigDecimal.ZERO);

        ResponseEntity<?> resultat =
            controller.retourner("P1");

        assertEquals(HttpStatus.OK,
                     resultat.getStatusCode());
        assertNotNull(resultat.getBody());
        verify(service).retourner("P1");
    }

    @Test
    void doitRetourner404SiPretIntrouvable() {
        when(service.retourner("P0"))
            .thenThrow(new NoSuchElementException());

        ResponseEntity<?> resultat =
            controller.retourner("P0");

        assertEquals(HttpStatus.NOT_FOUND,
                     resultat.getStatusCode());
    }

    @Test
    void doitRetourner409SiPretDejaRetourne() {
        when(service.retourner("P1"))
            .thenThrow(new IllegalStateException(
                "Pret deja retourne"));

        ResponseEntity<?> resultat =
            controller.retourner("P1");

        assertEquals(HttpStatus.CONFLICT,
                     resultat.getStatusCode());
    }
}
