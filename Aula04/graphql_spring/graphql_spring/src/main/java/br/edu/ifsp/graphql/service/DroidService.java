package br.edu.ifsp.graphql.service;

import br.edu.ifsp.graphql.model.Droid;
import br.edu.ifsp.graphql.repository.DroidRepository;

public class DroidService {
    private final DroidRepository droidRepository;

    public DroidService() {
        this.droidRepository = new DroidRepository();
    }

    public Droid findDroidById(String id) {
        return droidRepository.findDroidById(id);
    }

    public Droid createDroid(String id, String name, String primaryFunction) {
        Droid newDroid = new Droid();
        newDroid.setId(id);
        newDroid.setName(name);
        newDroid.setPrimaryFunction(primaryFunction);
        droidRepository.saveDroid(newDroid);
        return newDroid;
    }
}