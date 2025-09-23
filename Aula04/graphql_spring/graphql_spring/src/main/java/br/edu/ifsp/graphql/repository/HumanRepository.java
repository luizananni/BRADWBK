package br.edu.ifsp.graphql.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import br.edu.ifsp.graphql.model.Human;

@Repository
public class HumanRepository {
    private List<Human> humans = new ArrayList<>();

    public HumanRepository() {
        Human luke = new Human();
        luke.setId("1000");
        luke.setName("Luke Skywalker");
        luke.setHomePlanet("Tatooine");

        Human vader = new Human();
        vader.setId("1001");
        vader.setName("Darth Vader");
        vader.setHomePlanet("Tatooine");

        luke.getFriends().add(vader);
        vader.getFriends().add(luke);

        humans.add(luke);
        humans.add(vader);
    }

    public List<Human> findAllHumans() {
        return humans;
    }

    public Human findHumanById(String id) {
        return humans.stream()
                .filter(human -> human.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void saveHuman(Human human) {
        if (human.getId() == null || human.getId().isEmpty()) {
            human.setId(String.valueOf(humans.size() + 1));
        }
        humans.add(human);
    }

    public void updateHuman(Human human) {
        Human existingHuman = findHumanById(human.getId());
        if (existingHuman != null) {
            existingHuman.setName(human.getName());
            existingHuman.setHomePlanet(human.getHomePlanet());
            existingHuman.setHeight(human.getHeight());
        }
    }

    public void deleteHuman(String id) {
        humans.removeIf(human -> human.getId().equals(id));
    }
}