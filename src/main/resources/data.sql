INSERT INTO oficina (nome, endereco, especialidade) VALUES 
('Oficina Central', 'Rua A, 123', 'Elétrica'),
('Mecânica do João', 'Av. B, 456', 'Mecânica Geral');

INSERT INTO carro (marca, modelo, ano, problema, diagnostico) VALUES
('Toyota', 'Corolla', 2018, 'Barulho ao frear', 'Substituir pastilhas'),
('Volkswagen', 'Gol', 2015, 'Aquecimento', 'Válvula termostática com defeito'),
('Chevrolet', 'Onix', 2020, 'Luz injeção acesa', 'Sonda lambda com leitura irregular');

INSERT INTO oficina_carros (oficina_id, carro_id) VALUES (1,1), (1,2), (2,3);
