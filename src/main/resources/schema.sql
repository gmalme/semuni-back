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

-- carro com FK para oficina (N:1)
CREATE TABLE carro (
                       id IDENTITY PRIMARY KEY,
                       marca VARCHAR(100) NOT NULL,
                       modelo VARCHAR(100) NOT NULL,
                       ano INT,
                       problema VARCHAR(1000),
                       diagnostico VARCHAR(4000),

    -- associação
                       oficina_id BIGINT,
                       CONSTRAINT fk_carro_oficina
                           FOREIGN KEY (oficina_id)
                               REFERENCES oficina(id)
                               ON DELETE SET NULL
);

-- índice para acelerar consultas por oficina
CREATE INDEX idx_carro_oficina_id ON carro(oficina_id);
