package br.edu.ifsp.graphql.service;

import br.edu.ifsp.graphql.model.Human;
import br.edu.ifsp.graphql.repository.HumanRepository;

import java.util.List;

public class HumanService {
    private final HumanRepository humanRepository;

    public HumanService() {
        this.humanRepository = new HumanRepository();
    }

    public Human findHumanById(String id) {
        return humanRepository.findHumanById(id);
    }

    public List<Human> findAllHumans() {
        return humanRepository.findAllHumans();
    }

    public Human createHuman(String id, String name, Float height) {
        Human newHuman = new Human();
        newHuman.setId(id);
        newHuman.setName(name);
        newHuman.setHeight(height);
        humanRepository.saveHuman(newHuman);
        return newHuman;
    }
}