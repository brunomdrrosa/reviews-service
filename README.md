# reviews-service

Microservice simples (Java 21 + Spring Boot) para avaliações e comentários de livros.

Port: `8081`

Endpoints

- GET `/reviews/books/{bookId}` - lista comentários e avaliações do livro
- POST `/reviews` - cria avaliação
- GET `/reviews/books/{bookId}/average` - retorna média, contagem e `wellRated`

Exemplo payload (POST /reviews):

```
{
  "bookId": 42,
  "rating": 5,
  "comment": "Excelente livro!",
  "user": "bruno"
}
```

Rodar:

```bash
mvn -q spring-boot:run
# ou empacotar
mvn -q package
java -jar target/reviews-service-0.0.1-SNAPSHOT.jar
```

Exemplos curl:

```bash
# criar review
curl -X POST http://localhost:8081/reviews \
  -H "Content-Type: application/json" \
  -d '{"bookId":42,"rating":5,"comment":"Ótimo","user":"bruno"}'

# listar reviews
curl http://localhost:8081/reviews/books/42

# média
curl http://localhost:8081/reviews/books/42/average
```
