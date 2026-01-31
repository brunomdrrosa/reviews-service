CREATE TABLE IF NOT EXISTS avaliacoes (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  book_id VARCHAR(100),
  isbn VARCHAR(50) NOT NULL,
  rating INT,
  comentario VARCHAR(1000),
  usuario VARCHAR(200),
  created_at TIMESTAMP
);
