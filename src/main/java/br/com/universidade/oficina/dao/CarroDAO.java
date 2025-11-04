package br.com.universidade.oficina.dao;

import br.com.universidade.oficina.model.Carro;
import br.com.universidade.oficina.repository.CarroRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
public class CarroDAO {
    private final CarroRepository repository;
    public CarroDAO(CarroRepository repository) { this.repository = repository; }
    public Carro save(Carro c) { return repository.save(c); }
    public List<Carro> saveAll(List<Carro> carros) { return repository.saveAll(carros); }
    public Optional<Carro> findById(Long id) { return repository.findById(id); }
    public List<Carro> findAll() { return repository.findAll(); }
    public void deleteById(Long id) { repository.deleteById(id); }
    public void deleteAllById(Iterable<Long> ids) { repository.deleteAllById(ids); }
}
