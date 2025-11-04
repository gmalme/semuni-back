package br.com.universidade.oficina.dao;

import br.com.universidade.oficina.model.Oficina;
import br.com.universidade.oficina.repository.OficinaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class OficinaDAO {
    private final OficinaRepository repository;

    public OficinaDAO(OficinaRepository repository) {
        this.repository = repository;
    }

    public Oficina save(Oficina o) {
        return repository.save(o);
    }

    public Optional<Oficina> findById(Long id) {
        return repository.findById(id);
    }

    public List<Oficina> findAll() {
        return repository.findAll();
    }

    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
