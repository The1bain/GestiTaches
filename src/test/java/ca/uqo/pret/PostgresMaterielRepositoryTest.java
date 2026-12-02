
package ca.uqo.pret;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.sql.ResultSet;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

class PostgresMaterielRepositoryTest {

    private JdbcTemplate jdbc;
    private PostgresMaterielRepository repository;

    @BeforeEach
    void setUp() {
        jdbc = mock(JdbcTemplate.class);
        repository = new PostgresMaterielRepository(jdbc);
    }

    @Test
    void doitSauvegarderUnMateriel() {
        Materiel materiel = new Materiel("M1", "Ordinateur");

        repository.sauvegarder(materiel);

        verify(jdbc).update(
                anyString(),
                eq("M1"),
                eq("Ordinateur"),
                eq("DISPONIBLE")
        );
    }

    @Test
    void doitSupprimerUnMateriel() {
        repository.supprimerParId("M1");

        verify(jdbc).update(
                anyString(),
                eq("M1")
        );
    }

    @Test
    void doitRetournerUneListeVide() {
        when(jdbc.query(
                anyString(),
                any(RowMapper.class)
        )).thenReturn(List.of());

        assertTrue(repository.trouverTous().isEmpty());
    }

    @Test
    void doitRetournerUnMaterielInexistant() {
        when(jdbc.query(
                anyString(),
                any(RowMapper.class),
                eq("M99")
        )).thenReturn(List.of());

        assertTrue(repository.trouverParId("M99").isEmpty());
    }

    @Test
    void doitConvertirUnMaterielDepuisPostgres()
            throws Exception {

        ResultSet rs = mock(ResultSet.class);

        when(rs.getString("id")).thenReturn("M1");
        when(rs.getString("nom")).thenReturn("Ordinateur");
        when(rs.getString("statut")).thenReturn("EMPRUNTE");

        when(jdbc.query(
                anyString(),
                any(RowMapper.class),
                eq("M1")
        )).thenAnswer(invocation -> {

            RowMapper<Materiel> mapper =
                    invocation.getArgument(1);

            Materiel materiel = mapper.mapRow(rs, 0);

            return List.of(materiel);
        });

        Materiel resultat =
                repository.trouverParId("M1").orElseThrow();

        assertEquals("M1", resultat.getId());
        assertEquals("Ordinateur", resultat.getNom());
        assertEquals(Statut.EMPRUNTE, resultat.getStatut());
    }
}
