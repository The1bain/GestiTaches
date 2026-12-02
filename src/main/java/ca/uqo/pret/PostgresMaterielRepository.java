
package ca.uqo.pret;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PostgresMaterielRepository implements MaterielRepository {

    private final JdbcTemplate jdbc;

    public PostgresMaterielRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public Optional<Materiel> trouverParId(String id) {
        List<Materiel> resultats = jdbc.query(
                "SELECT id, nom, statut FROM materiels WHERE id = ?",
                (rs, rowNum) -> convertir(rs),
                id
        );

        return resultats.stream().findFirst();
    }

    @Override
    public void sauvegarder(Materiel materiel) {
        jdbc.update("""
                INSERT INTO materiels (id, nom, statut)
                VALUES (?, ?, ?)
                ON CONFLICT (id)
                DO UPDATE SET
                    nom = EXCLUDED.nom,
                    statut = EXCLUDED.statut
                """,
                materiel.getId(),
                materiel.getNom(),
                materiel.getStatut().name()
        );
    }

    @Override
    public List<Materiel> trouverTous() {
        return jdbc.query(
                "SELECT id, nom, statut FROM materiels",
                (rs, rowNum) -> convertir(rs)
        );
    }

    @Override
    public void supprimerParId(String id) {
        jdbc.update("DELETE FROM materiels WHERE id = ?", id);
    }

    private Materiel convertir(java.sql.ResultSet rs)
            throws java.sql.SQLException {

        Materiel materiel = new Materiel(
                rs.getString("id"),
                rs.getString("nom")
        );

        materiel.setStatut(
                Statut.valueOf(rs.getString("statut"))
        );

        return materiel;
    }
}
