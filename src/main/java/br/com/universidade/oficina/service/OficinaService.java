package br.com.universidade.oficina.service;

import br.com.universidade.oficina.dao.CarroDAO;
import br.com.universidade.oficina.dao.OficinaDAO;
import br.com.universidade.oficina.exception.ResourceNotFoundException;
import br.com.universidade.oficina.model.Oficina;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OficinaService {
    private final OficinaDAO oficinaDAO;
    private final CarroDAO carroDAO; // pode permanecer se você usar em outros métodos

    public OficinaService(OficinaDAO oficinaDAO, CarroDAO carroDAO) {
        this.oficinaDAO = oficinaDAO;
        this.carroDAO = carroDAO;
    }

    @Transactional(readOnly = true)
    public List<Oficina> listAll() {
        return oficinaDAO.findAll();
    }

    @Transactional(readOnly = true)
    public Oficina getById(Long id) {
        return oficinaDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Oficina não encontrada: id=" + id));
    }

    @Transactional
    public Oficina create(Oficina oficina) {
        // Ignora qualquer lista de carros que venha no payload
        Oficina nova = new Oficina();
        nova.setNome(oficina.getNome());
        nova.setEndereco(oficina.getEndereco());
        nova.setEspecialidade(oficina.getEspecialidade());
        // não tocar em nova.getCarros()
        return oficinaDAO.save(nova);
    }

    @Transactional
    public Oficina update(Long id, Oficina changes) {
        Oficina existing = getById(id);

        // Atualiza apenas campos próprios
        existing.setNome(changes.getNome());
        existing.setEndereco(changes.getEndereco());
        existing.setEspecialidade(changes.getEspecialidade());

        // NÃO mexer em existing.getCarros() aqui
        return oficinaDAO.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        // Com ON DELETE SET NULL na FK, basta excluir a oficina.
        // Os carros terão oficina_id = NULL automaticamente no banco.
        if (!oficinaDAO.existsById(id)) {
            throw new ResourceNotFoundException("Oficina não encontrada: id=" + id);
        }
        oficinaDAO.deleteById(id);
        // Não delete carros aqui.
    }
}
