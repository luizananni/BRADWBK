package com.example.ifgram.repository;

import com.example.ifgram.model.Postagem;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostagemRepository {
    private final Map<Long, Postagem> banco = new ConcurrentHashMap<>();
    private final AtomicLong contador = new AtomicLong(1);

    public List<Postagem> findAll() {
        return new ArrayList<>(banco.values());
    }

    public Optional<Postagem> findById(Long id) {
        return Optional.ofNullable(banco.get(id));
    }

    public Postagem save(Postagem postagem) {
        if (postagem.getId() == null) {
            postagem.setId(contador.getAndIncrement());
        }
        if (postagem.getDataCriacao() == null) {
            postagem.setDataCriacao(LocalDateTime.now());
        }
        banco.put(postagem.getId(), postagem);
        return postagem;
    }

    public void delete(Long id) {
        banco.remove(id);
    }
}
