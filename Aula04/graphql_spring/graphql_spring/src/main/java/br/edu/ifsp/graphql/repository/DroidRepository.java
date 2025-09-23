package br.edu.ifsp.graphql.repository;

import br.edu.ifsp.graphql.model.Droid;

import java.util.ArrayList;
import java.util.List;

public class DroidRepository {
    private List<Droid> droids = new ArrayList<>();

    public DroidRepository() {
        Droid r2d2 = new Droid();
        r2d2.setId("2000");
        r2d2.setName("R2-D2");
        r2d2.setPrimaryFunction("Astromech");

        Droid c3po = new Droid();
        c3po.setId("2001");
        c3po.setName("C-3PO");
        c3po.setPrimaryFunction("Protocol");

        droids.add(r2d2);
        droids.add(c3po);
    }

    public List<Droid> findAllDroids() {
        return droids;
    }

    public Droid findDroidById(String id) {
        return droids.stream()
                .filter(droid -> droid.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void saveDroid(Droid droid) {
        if (droid.getId() == null || droid.getId().isEmpty()) {
            droid.setId(String.valueOf(droids.size() + 1));
        }
        droids.add(droid);
    }

    public void updateDroid(Droid droid) {
        Droid existingDroid = findDroidById(droid.getId());
        if (existingDroid != null) {
            existingDroid.setName(droid.getName());
            existingDroid.setPrimaryFunction(droid.getPrimaryFunction());
        }
    }

    public void deleteDroid(String id) {
        droids.removeIf(droid -> droid.getId().equals(id));
    }
}