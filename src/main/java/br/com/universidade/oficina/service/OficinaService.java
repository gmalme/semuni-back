package br.com.universidade.oficina.service;

import br.com.universidade.oficina.dao.CarroDAO;
import br.com.universidade.oficina.dao.OficinaDAO;
import br.com.universidade.oficina.exception.ResourceNotFoundException;
import br.com.universidade.oficina.model.Carro;
import br.com.universidade.oficina.model.Oficina;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OficinaService {
    private final OficinaDAO oficinaDAO;
    private final CarroDAO carroDAO;

    public OficinaService(OficinaDAO oficinaDAO, CarroDAO carroDAO) {
        this.oficinaDAO = oficinaDAO;
        this.carroDAO = carroDAO;
    }

    public List<Oficina> listAll() {
        return oficinaDAO.findAll();
    }

    public Oficina getById(Long id) {
        return oficinaDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Oficina não encontrada: id=" + id));
    }

    @Transactional
    public Oficina create(Oficina oficina) {
        return oficinaDAO.save(oficina);
    }

    @Transactional
    public Oficina update(Long id, Oficina changes) {
        Oficina existing = getById(id);
        existing.setNome(changes.getNome());
        existing.setEndereco(changes.getEndereco());
        existing.setEspecialidade(changes.getEspecialidade());

        List<Carro> antigos = new ArrayList<>(existing.getCarros());
        existing.getCarros().clear();
        if (changes.getCarros() != null) {
            existing.getCarros().addAll(changes.getCarros());
        }
        Oficina saved = oficinaDAO.save(existing);

        Set<Long> novosIds = new HashSet<>();
        for (Carro c : saved.getCarros()) {
            if (c.getId() != null) novosIds.add(c.getId());
        }
        List<Long> apagar = new ArrayList<>();
        for (Carro c : antigos) {
            if (c.getId() != null && !novosIds.contains(c.getId())) {
                apagar.add(c.getId());
            }
        }
        if (!apagar.isEmpty()) {
            carroDAO.deleteAllById(apagar);
        }
        return saved;
    }

    @Transactional
    public void delete(Long id) {
        Oficina existing = getById(id);
        List<Long> ids = new ArrayList<>();
        for (Carro c : existing.getCarros()) {
            if (c.getId() != null) ids.add(c.getId());
        }
        oficinaDAO.deleteById(id);
        if (!ids.isEmpty()) {
            carroDAO.deleteAllById(ids);
        }
    }
}
