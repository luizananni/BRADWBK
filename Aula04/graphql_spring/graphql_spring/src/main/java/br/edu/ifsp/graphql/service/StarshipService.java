package br.edu.ifsp.graphql.service;

import br.edu.ifsp.graphql.model.Starship;
import br.edu.ifsp.graphql.repository.StarshipRepository;

import java.util.List;

public class StarshipService {
    private final StarshipRepository starshipRepository;

    public StarshipService() {
        this.starshipRepository = new StarshipRepository();
    }

    public List<Starship> findAllStarships() {
        return starshipRepository.findAllStarships();
    }

    public Starship createStarship(String id, String name, Float length) {
        Starship newStarship = new Starship();
        newStarship.setId(id);
        newStarship.setName(name);
        newStarship.setLength(length);
        starshipRepository.saveStarship(newStarship);
        return newStarship;
    }
}