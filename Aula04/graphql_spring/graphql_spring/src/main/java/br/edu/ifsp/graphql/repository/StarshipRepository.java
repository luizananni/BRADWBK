package br.edu.ifsp.graphql.repository;

import br.edu.ifsp.graphql.model.Starship;

import java.util.ArrayList;
import java.util.List;

public class StarshipRepository {
    private List<Starship> starships = new ArrayList<>();

    public StarshipRepository() {
        Starship falcon = new Starship();
        falcon.setId("3000");
        falcon.setName("Millennium Falcon");
        falcon.setLength(34.37f);

        starships.add(falcon);
    }

    public List<Starship> findAllStarships() {
        return starships;
    }

    public Starship findStarshipById(String id) {
        return starships.stream()
                .filter(starship -> starship.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void saveStarship(Starship starship) {
        if (starship.getId() == null || starship.getId().isEmpty()) {
            starship.setId(String.valueOf(starships.size() + 1));
        }
        starships.add(starship);
    }

    public void updateStarship(Starship starship) {
        Starship existingStarship = findStarshipById(starship.getId());
        if (existingStarship != null) {
            existingStarship.setName(starship.getName());
            existingStarship.setLength(starship.getLength());
        }
    }

    public void deleteStarship(String id) {
        starships.removeIf(starship -> starship.getId().equals(id));
    }
}