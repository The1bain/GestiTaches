
package ca.uqo.pret;

import java.util.List;
import java.util.Optional;

public interface MaterielRepository {

    Optional<Materiel> trouverParId(String id);

    void sauvegarder(Materiel materiel);

    List<Materiel> trouverTous();

    void supprimerParId(String id);
}
