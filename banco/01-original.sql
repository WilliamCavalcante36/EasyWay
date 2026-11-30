CREATE DATABASE IF NOT EXISTS easyway_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE easyway_db;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(180) NOT NULL,
    senha_hash VARCHAR(255) NOT NULL,

    perfil ENUM('USUARIO', 'VENDEDOR', 'ADMIN')
        NOT NULL DEFAULT 'USUARIO',

    status ENUM('ATIVO', 'INATIVO', 'BLOQUEADO')
        NOT NULL DEFAULT 'ATIVO',

    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    PRIMARY KEY (id),
    UNIQUE (email)
);

CREATE TABLE IF NOT EXISTS barracas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(225) NOT NULL,

    latitude DECIMAL(10,7) NOT NULL,
    longitude DECIMAL(10,7) NOT NULL,

    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS categorias(
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255) NOT NULL,

    PRIMARY KEY (id),
    UNIQUE (nome)

);

CREATE TABLE IF NOT EXISTS barracas_categorias(
    id BIGINT NOT NULL AUTO_INCREMENT,
    barracas_id BIGINT NOT NULL,
    categoria_id BIGINT NOT NULL,

   PRIMARY KEY (id),
    FOREIGN KEY (barracas_id)
    REFERENCES barracas(id),
    FOREIGN KEY (categoria_id)
    REFERENCES categorias(id),
    UNIQUE (barracas_id, categoria_id)

);

CREATE TABLE IF NOT EXISTS vendedor_barracas(
    id BIGINT NOT NULL AUTO_INCREMENT,
    usuario_id BIGINT NOT NULL,
    barraca_id BIGINT NOT NULL,

    PRIMARY KEY (id),
    FOREIGN KEY (usuario_id)
    REFERENCES usuarios(id),
    FOREIGN KEY (barraca_id)
    REFERENCES barracas(id), 
    UNIQUE (usuario_id, barraca_id)

);

CREATE TABLE IF NOT EXISTS produtos(
    id BIGINT NOT NULL AUTO_INCREMENT,
    nome VARCHAR (120) NOT NULL,
    descricao VARCHAR (200) NOT NULL,
    preco DECIMAL (10,2),

    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS barracas_produtos(
    id BIGINT NOT NULL AUTO_INCREMENT,
    barraca_id BIGINT NOT NULL,
    produto_id BIGINT NOT NULL,

    PRIMARY KEY (id),
    FOREIGN KEY (barraca_id)
    REFERENCES barracas(id),
    FOREIGN KEY (produto_id)
    REFERENCES produtos(id),
    UNIQUE (barraca_id, produto_id)

);

CREATE TABLE IF NOT EXISTS horarios_funcionamento(
    id BIGINT NOT NULL AUTO_INCREMENT,
    dia_semana VARCHAR(20) NOT NULL,
    horario_abertura TIME,
    horario_funcionamento TIME,
    funcionamento BOOLEAN NOT NULL,
    PRIMARY KEY (id)
   
);


