package com.example.ifgram.controller;

import com.example.ifgram.model.Postagem;
import com.example.ifgram.repository.PostagemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostagemController {

    private final PostagemRepository repository;

    public PostagemController(PostagemRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Postagem> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Postagem> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Postagem> criar(@RequestBody Postagem postagem) {
        Postagem salvo = repository.save(postagem);
        return ResponseEntity.status(201).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Postagem> atualizar(@PathVariable Long id, @RequestBody Postagem postagem) {
        return repository.findById(id)
                .map(existente -> {
                    existente.setTitulo(postagem.getTitulo());
                    existente.setConteudo(postagem.getConteudo());
                    repository.save(existente);
                    return ResponseEntity.ok(existente);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        return repository.findById(id)
                .map(p -> {
                    repository.delete(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
