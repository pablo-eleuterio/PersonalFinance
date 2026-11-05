CREATE TABLE usuarios(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR (100) NOT NULL,
    email VARCHAR (150) UNIQUE,
    telefone VARCHAR (20) UNIQUE,
    senha VARCHAR (255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_usuario_contato
            CHECK (email IS NOT NULL OR telefone IS NOT NULL)
);