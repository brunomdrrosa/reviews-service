package org.example.avaliacoes.service;

import org.example.avaliacoes.dto.AvaliacaoRequest;
import org.example.avaliacoes.model.Avaliacao;
import org.example.avaliacoes.repository.AvaliacaoRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class AvaliacaoService {
    private final AvaliacaoRepository repository;

    public AvaliacaoService(AvaliacaoRepository repository) {
        this.repository = repository;
    }

    public Avaliacao add(AvaliacaoRequest req){
        Avaliacao a = new Avaliacao();
        a.setBookId(req.getBookId());
        a.setIsbn(req.getIsbn());
        a.setRating(req.getRating());
        a.setComentario(req.getComentario());
        a.setUser(req.getUser());
        a.setCreatedAt(Instant.now());
        return repository.save(a);
    }

    public List<Avaliacao> findByBook(String isbn){
        return repository.findByIsbn(isbn);
    }

    public double average(String isbn){
        var list = repository.findByIsbn(isbn);
        if(list == null || list.isEmpty()) return 0.0;
        return list.stream().mapToInt(Avaliacao::getRating).average().orElse(0.0);
    }
}
