package br.com.universidade.oficina.service;

import br.com.universidade.oficina.dao.CarroDAO;
import br.com.universidade.oficina.exception.ResourceNotFoundException;
import br.com.universidade.oficina.model.Carro;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CarroService {

    private final CarroDAO carroDAO;

    public CarroService(CarroDAO carroDAO) {
        this.carroDAO = carroDAO;
    }

    public List<Carro> listAll() {
        return carroDAO.findAll();
    }

    public Carro getById(Long id) {
        return carroDAO.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Carro não encontrado: id=" + id));
    }

    @Transactional
    public Carro create(Carro carro) {
        return carroDAO.save(carro);
    }

    @Transactional
    public Carro update(Long id, Carro changes) {
        Carro existing = getById(id);

        existing.setMarca(changes.getMarca());
        existing.setModelo(changes.getModelo());
        existing.setAno(changes.getAno());
        existing.setProblema(changes.getProblema());
        existing.setDiagnostico(changes.getDiagnostico());

        return carroDAO.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        // dispara 404 se não existir
        getById(id);
        carroDAO.deleteById(id);
    }
}
