
package ca.uqo.pret;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresPretRepository implements PretRepository {

    private final JdbcTemplate jdbc;

    public PostgresPretRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private Pret convertir(ResultSet rs, int rowNum)
            throws SQLException {

        return new Pret(
            rs.getString("id"),
            rs.getString("materiel_id"),
            rs.getString("emprunteur_id"),
            rs.getDate("debut").toLocalDate(),
            rs.getDate("echeance").toLocalDate(),
            rs.getDate("retour") == null
                ? null
                : rs.getDate("retour").toLocalDate()
        );
    }

    @Override
    public void sauvegarder(Pret pret) {
        jdbc.update("""
            INSERT INTO prets
                (id, materiel_id, emprunteur_id,
                 debut, echeance, retour)
            VALUES (?, ?, ?, ?, ?, ?)
            ON CONFLICT (id)
            DO UPDATE SET
                materiel_id = EXCLUDED.materiel_id,
                emprunteur_id = EXCLUDED.emprunteur_id,
                debut = EXCLUDED.debut,
                echeance = EXCLUDED.echeance,
                retour = EXCLUDED.retour
            """,
            pret.id(),
            pret.materielId(),
            pret.emprunteurId(),
            pret.debut(),
            pret.echeance(),
            pret.retour()
        );
    }

    @Override
    public Optional<Pret> trouverParId(String id) {
        List<Pret> resultats = jdbc.query(
            "SELECT * FROM prets WHERE id = ?",
            this::convertir,
            id
        );

        return resultats.stream().findFirst();
    }

    @Override
    public List<Pret> pretsActifsDe(String emprunteurId) {
        return jdbc.query(
            """
            SELECT * FROM prets
            WHERE emprunteur_id = ?
              AND retour IS NULL
            """,
            this::convertir,
            emprunteurId
        );
    }
}
