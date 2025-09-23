package br.edu.ifsp.graphql.controller;
import java.util.List;

import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import br.edu.ifsp.graphql.model.Human;
import br.edu.ifsp.graphql.repository.HumanRepository;

@Controller
public class HumanController {

    private final HumanRepository humanRepository;

    public HumanController(HumanRepository humanRepository) {
        this.humanRepository = humanRepository;
    }

    @QueryMapping
    public List<Human> humans() {
        return humanRepository.findAllHumans();
    }
}
