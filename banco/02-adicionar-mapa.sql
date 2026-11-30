USE easyway_db;
-- Executar uma vez depois de 01-original.sql. Nao apaga registros existentes.
CREATE TABLE pontos_mapa (id BIGINT AUTO_INCREMENT PRIMARY KEY, nome VARCHAR(120) NOT NULL, tipo VARCHAR(20) NOT NULL, x DOUBLE NOT NULL, y DOUBLE NOT NULL, latitude DOUBLE, longitude DOUBLE);
CREATE TABLE conexoes (id BIGINT AUTO_INCREMENT PRIMARY KEY, origem_id BIGINT NOT NULL, destino_id BIGINT NOT NULL, distancia_metros DOUBLE NOT NULL, bidirecional BOOLEAN NOT NULL, FOREIGN KEY(origem_id) REFERENCES pontos_mapa(id), FOREIGN KEY(destino_id) REFERENCES pontos_mapa(id), CHECK(distancia_metros>0), CHECK(origem_id<>destino_id), UNIQUE(origem_id,destino_id));
ALTER TABLE barracas ADD COLUMN ponto_mapa_id BIGINT NULL;
ALTER TABLE barracas ADD CONSTRAINT fk_barraca_ponto FOREIGN KEY(ponto_mapa_id) REFERENCES pontos_mapa(id);
