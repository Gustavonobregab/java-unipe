CREATE DATABASE IF NOT EXISTS catalogo_midia CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE catalogo_midia;

CREATE TABLE IF NOT EXISTS item_midia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor_diretor VARCHAR(255) NOT NULL,
    ano_lancamento INT NOT NULL,
    genero VARCHAR(100) NOT NULL,
    sinopse TEXT,
    tipo_midia VARCHAR(20) NOT NULL CHECK (tipo_midia IN ('Livro', 'Filme', 'Série')),
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_titulo (titulo),
    INDEX idx_autor_diretor (autor_diretor),
    INDEX idx_tipo_midia (tipo_midia)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO item_midia (titulo, autor_diretor, ano_lancamento, genero, sinopse, tipo_midia) VALUES
('O Senhor dos Anéis', 'J.R.R. Tolkien', 1954, 'Fantasia', 'Uma épica jornada pela Terra Média para destruir o Um Anel.', 'Livro'),
('Matrix', 'Lana Wachowski, Lilly Wachowski', 1999, 'Ficção Científica', 'Um programador descobre que a realidade é uma simulação.', 'Filme'),
('Breaking Bad', 'Vince Gilligan', 2008, 'Drama', 'Um professor de química se torna um fabricante de metanfetamina.', 'Série'),
('1984', 'George Orwell', 1949, 'Distopia', 'Uma sociedade totalitária controlada pelo Grande Irmão.', 'Livro'),
('Inception', 'Christopher Nolan', 2010, 'Ficção Científica', 'Um ladrão especializado em entrar nos sonhos das pessoas.', 'Filme');

