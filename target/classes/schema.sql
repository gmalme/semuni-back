DROP TABLE IF EXISTS oficina_carros;
DROP TABLE IF EXISTS carro;
DROP TABLE IF EXISTS oficina;

CREATE TABLE oficina (
  id IDENTITY PRIMARY KEY,
  nome VARCHAR(120) NOT NULL,
  endereco VARCHAR(255),
  especialidade VARCHAR(120)
);

CREATE TABLE carro (
  id IDENTITY PRIMARY KEY,
  marca VARCHAR(100) NOT NULL,
  modelo VARCHAR(100) NOT NULL,
  ano INT,
  problema VARCHAR(1000),
  diagnostico VARCHAR(4000)
);

-- Tabela de relacionamento (OneToMany unidirecional Oficina -> Carros)
CREATE TABLE oficina_carros (
  oficina_id BIGINT NOT NULL,
  carro_id BIGINT NOT NULL,
  PRIMARY KEY (oficina_id, carro_id),
  CONSTRAINT fk_oficina FOREIGN KEY (oficina_id) REFERENCES oficina(id) ON DELETE CASCADE,
  CONSTRAINT fk_carro   FOREIGN KEY (carro_id)   REFERENCES carro(id)    ON DELETE CASCADE
);

CREATE INDEX idx_oficina_carros_oficina ON oficina_carros(oficina_id);
CREATE INDEX idx_oficina_carros_carro   ON oficina_carros(carro_id);
