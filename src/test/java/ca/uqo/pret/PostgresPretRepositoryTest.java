
package ca.uqo.pret;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.sql.Date;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

class PostgresPretRepositoryTest {

    private JdbcTemplate jdbc;
    private PostgresPretRepository repository;

    @BeforeEach
    void setUp() {
        jdbc = mock(JdbcTemplate.class);
        repository = new PostgresPretRepository(jdbc);
    }

    @Test
    void doitSauvegarderUnPret() {
        Pret pret = creerPret();

        repository.sauvegarder(pret);

        verify(jdbc).update(
            anyString(),
            eq("P1"),
            eq("M1"),
            eq("E1"),
            eq(pret.debut()),
            eq(pret.echeance()),
            isNull()
        );
    }

    @Test
    void doitTrouverUnPretParId() {
        Pret pret = creerPret();

        when(jdbc.query(
            anyString(),
            any(RowMapper.class),
            eq("P1")
        )).thenReturn(List.of(pret));

        Optional<Pret> resultat =
            repository.trouverParId("P1");

        assertTrue(resultat.isPresent());
        assertEquals("P1", resultat.get().id());
    }

    @Test
    void doitRetournerVideSiPretIntrouvable() {
        when(jdbc.query(
            anyString(),
            any(RowMapper.class),
            eq("P0")
        )).thenReturn(List.of());

        assertTrue(
            repository.trouverParId("P0").isEmpty()
        );
    }

    @Test
    void doitListerLesPretsActifs() {
        Pret pret = creerPret();

        when(jdbc.query(
            anyString(),
            any(RowMapper.class),
            eq("E1")
        )).thenReturn(List.of(pret));

        List<Pret> resultat =
            repository.pretsActifsDe("E1");

        assertEquals(1, resultat.size());
        assertEquals("P1", resultat.get(0).id());
    }

    @Test
    void doitConvertirUnPretActif() throws Exception {
        ResultSet rs = mock(ResultSet.class);

        when(rs.getString("id")).thenReturn("P1");
        when(rs.getString("materiel_id")).thenReturn("M1");
        when(rs.getString("emprunteur_id")).thenReturn("E1");
        when(rs.getDate("debut"))
            .thenReturn(Date.valueOf("2026-12-04"));
        when(rs.getDate("echeance"))
            .thenReturn(Date.valueOf("2026-12-11"));
        when(rs.getDate("retour")).thenReturn(null);

        Pret pret = convertirDepuisJdbc(rs);

        assertEquals("P1", pret.id());
        assertTrue(pret.estActif());
    }

    @Test
    void doitConvertirUnPretRetourne() throws Exception {
        ResultSet rs = mock(ResultSet.class);

        when(rs.getString("id")).thenReturn("P1");
        when(rs.getString("materiel_id")).thenReturn("M1");
        when(rs.getString("emprunteur_id")).thenReturn("E1");
        when(rs.getDate("debut"))
            .thenReturn(Date.valueOf("2026-12-04"));
        when(rs.getDate("echeance"))
            .thenReturn(Date.valueOf("2026-12-11"));
        when(rs.getDate("retour"))
            .thenReturn(Date.valueOf("2026-12-05"));

        Pret pret = convertirDepuisJdbc(rs);

        assertEquals(LocalDate.of(2026, 12, 5),
                     pret.retour());
        assertFalse(pret.estActif());
    }

    private Pret convertirDepuisJdbc(ResultSet rs)
            throws Exception {

        when(jdbc.query(
            anyString(),
            any(RowMapper.class),
            eq("P1")
        )).thenAnswer(invocation -> {
            RowMapper<Pret> mapper =
                invocation.getArgument(1);
            return List.of(mapper.mapRow(rs, 0));
        });

        return repository.trouverParId("P1").orElseThrow();
    }

    private Pret creerPret() {
        return new Pret(
            "P1",
            "M1",
            "E1",
            LocalDate.of(2026, 12, 4),
            LocalDate.of(2026, 12, 11),
            null
        );
    }
}
