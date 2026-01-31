package org.example.avaliacoes.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class AvaliacaoRequest {
    @NotNull
    private String bookId;

    @NotNull
    private String isbn;

    @Min(1)
    @Max(5)
    private int rating;

    private String comentario;

    @NotNull
    private String user;

    public AvaliacaoRequest() {}

    public AvaliacaoRequest(String bookId, String isbn, int rating, String comentario, String user) {
        this.bookId = bookId;
        this.isbn = isbn;
        this.rating = rating;
        this.comentario = comentario;
        this.user = user;
    }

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
}
