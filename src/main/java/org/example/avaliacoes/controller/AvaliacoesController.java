package org.example.avaliacoes.controller;

import jakarta.validation.Valid;
import org.example.avaliacoes.dto.AvaliacaoRequest;
import org.example.avaliacoes.model.Avaliacao;
import org.example.avaliacoes.service.AvaliacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacoesController {

    private final AvaliacaoService service;

    public AvaliacoesController(AvaliacaoService service) {
        this.service = service;
    }

    @GetMapping("/books/{isbn}")
    public ResponseEntity<List<Avaliacao>> getByBook(@PathVariable String isbn){
        return ResponseEntity.ok(service.findByBook(isbn));
    }

    @PostMapping
    public ResponseEntity<Avaliacao> create(@Valid @RequestBody AvaliacaoRequest req){
        var created = service.add(req);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/books/{isbn}/average")
    public ResponseEntity<Map<String,Object>> average(@PathVariable String isbn){
        double avg = service.average(isbn);
        int count = service.findByBook(isbn).size();
        boolean wellRated = avg >= 4.0 && count > 0;
        Map<String,Object> resp = new HashMap<>();
        resp.put("isbn", isbn);
        resp.put("average", Math.round(avg * 100.0) / 100.0);
        resp.put("count", count);
        resp.put("wellRated", wellRated);
        return ResponseEntity.ok(resp);
    }
}
