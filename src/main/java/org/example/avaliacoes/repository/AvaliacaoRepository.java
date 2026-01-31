package org.example.avaliacoes.repository;

import org.example.avaliacoes.model.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {
    List<Avaliacao> findByIsbn(String isbn);
}
