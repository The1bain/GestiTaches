
package ca.uqo.pret;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryMaterielRepository implements MaterielRepository {

    private final Map<String, Materiel> materiels = new HashMap<>();

    @Override
    public Optional<Materiel> trouverParId(String id) {
        return Optional.ofNullable(materiels.get(id));
    }

    @Override
    public void sauvegarder(Materiel materiel) {
        materiels.put(materiel.getId(), materiel);
    }

    @Override
    public List<Materiel> trouverTous() {
        return new ArrayList<>(materiels.values());
    }

    @Override
    public void supprimerParId(String id) {
        materiels.remove(id);
    }
}
