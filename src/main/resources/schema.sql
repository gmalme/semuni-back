-- limpa tudo (inclui a antiga join table, que não será mais usada)
DROP TABLE IF EXISTS oficina_carros;
DROP TABLE IF EXISTS carro;
DROP TABLE IF EXISTS oficina;

-- oficina
CREATE TABLE oficina (
                         id IDENTITY PRIMARY KEY,
                         nome VARCHAR(120) NOT NULL,
                         endereco VARCHAR(255),
                         especialidade VARCHAR(120)
);

-- TO DO: criar a tabela "carro" (foi removida para ser implementada em aula)
-- TO DO: a tabela "carro" deve conter:
--   - id IDENTITY PRIMARY KEY
--   - marca VARCHAR(100) NOT NULL
--   - modelo VARCHAR(100) NOT NULL
--   - ano INT
--   - problema VARCHAR(1000)
--   - diagnostico VARCHAR(4000)
--   - oficina_id BIGINT (FK para oficina.id) com ON DELETE SET NULL
-- TO DO: criar o índice "idx_carro_oficina_id" em carro(oficina_id) após a criação da tabela

-- OBS: o índice abaixo dependia da tabela carro e também foi removido.
-- CREATE INDEX idx_carro_oficina_id ON carro(oficina_id);
