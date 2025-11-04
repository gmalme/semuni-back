package br.com.universidade.oficina.dao;

import org.springframework.stereotype.Component;
// import br.com.universidade.oficina.model.Carro;
// import br.com.universidade.oficina.repository.CarroRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Component
public class CarroDAO {

    // TO DO: injetar o CarroRepository via construtor
    // private final CarroRepository repository;
    // public CarroDAO(CarroRepository repository) { this.repository = repository; }

    // TO DO: delegar para repository.save(c)
    public Object save(Object c) { // troque Object por Carro quando implementar
        // TO DO: implementar persistência
        return null;
    }

    // TO DO: delegar para repository.saveAll(carros)
    public List<?> saveAll(List<?> carros) { // troque ? por Carro quando implementar
        // TO DO: implementar persistência em lote
        return Collections.emptyList();
    }

    // TO DO: delegar para repository.findById(id)
    public Optional<?> findById(Long id) { // troque ? por Carro quando implementar
        // TO DO: implementar busca por id
        return Optional.empty();
    }

    // TO DO: delegar para repository.findAll()
    public List<?> findAll() { // troque ? por Carro quando implementar
        // TO DO: implementar listagem
        return Collections.emptyList();
    }

    // TO DO: delegar para repository.deleteById(id)
    public void deleteById(Long id) {
        // TO DO: implementar exclusão por id
    }

    // TO DO: delegar para repository.deleteAllById(ids)
    public void deleteAllById(Iterable<Long> ids) {
        // TO DO: implementar exclusão em lote por ids
    }
}
