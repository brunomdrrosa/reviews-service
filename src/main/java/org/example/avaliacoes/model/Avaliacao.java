package org.example.avaliacoes.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "avaliacoes")
public class Avaliacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_id")
    private String bookId;

    @Column(nullable = false)
    private String isbn;

    private int rating;

    @Column(name = "comentario")
    private String comentario;

    @Column(name = "usuario")
    private String user;

    @Column(name = "created_at")
    private Instant createdAt;

    public Avaliacao() {}

    public Avaliacao(Long id, String bookId, String isbn, int rating, String comentario, String user, Instant createdAt) {
        this.id = id;
        this.bookId = bookId;
        this.isbn = isbn;
        this.rating = rating;
        this.comentario = comentario;
        this.user = user;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBookId() { return bookId; }
    public void setBookId(String bookId) { this.bookId = bookId; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }
    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
