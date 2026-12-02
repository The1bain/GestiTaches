
package ca.uqo.pret;

import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

class PostgresMaterielRepositoryIT {

    @Test
    void doitVerifierPersistancePostgres() {

        String url = System.getenv("SPRING_DATASOURCE_URL");
        String user = System.getenv("SPRING_DATASOURCE_USERNAME");
        String password = System.getenv("SPRING_DATASOURCE_PASSWORD");

        assertNotNull(url, "URL PostgreSQL manquante");
        assertNotNull(user, "Utilisateur PostgreSQL manquant");
        assertNotNull(password, "Mot de passe PostgreSQL manquant");

        DriverManagerDataSource dataSource =
                new DriverManagerDataSource(url, user, password);

        JdbcTemplate jdbc = new JdbcTemplate(dataSource);

        PostgresMaterielRepository repository =
                new PostgresMaterielRepository(jdbc);

        String id = "TEST-" + UUID.randomUUID();

        try {
            Materiel materiel = new Materiel(id, "Materiel de test");

            repository.sauvegarder(materiel);

            Materiel retrouve =
                    repository.trouverParId(id).orElseThrow();

            assertEquals("Materiel de test", retrouve.getNom());
            assertEquals(Statut.DISPONIBLE, retrouve.getStatut());

            Materiel modifie =
                    new Materiel(id, "Materiel modifie");

            modifie.setStatut(Statut.EN_REPARATION);
            repository.sauvegarder(modifie);

            Materiel resultat =
                    repository.trouverParId(id).orElseThrow();

            assertEquals("Materiel modifie", resultat.getNom());
            assertEquals(Statut.EN_REPARATION, resultat.getStatut());

            assertTrue(repository.trouverTous().stream()
                    .anyMatch(m -> id.equals(m.getId())));

        } finally {
            repository.supprimerParId(id);
        }

        assertTrue(repository.trouverParId(id).isEmpty());
    }
}
