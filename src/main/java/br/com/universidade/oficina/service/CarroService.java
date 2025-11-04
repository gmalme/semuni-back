package br.com.universidade.oficina.service;

// import br.com.universidade.oficina.dao.CarroDAO;
// import br.com.universidade.oficina.exception.ResourceNotFoundException;
// import br.com.universidade.oficina.model.Carro;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
public class CarroService {

    // private final CarroDAO carroDAO;

    // TO DO: injetar CarroDAO via construtor
    // public CarroService(CarroDAO carroDAO) { this.carroDAO = carroDAO; }

    // TO DO: retornar carroDAO.findAll()
    public List<?> listAll() { // troque ? por Carro quando implementar
        // TO DO: implementar chamada ao DAO
        return Collections.emptyList();
    }

    // TO DO: buscar por id; se vazio, lançar ResourceNotFoundException
    public Object getById(Long id) { // troque Object por Carro quando implementar
        // TO DO: implementar chamada ao DAO + exceção 404
        return null;
    }

    @Transactional
    public Object create(Object carro) { // troque Object por Carro quando implementar
        // TO DO: validar/normalizar dados e delegar para carroDAO.save(carro)
        return null;
    }

    @Transactional
    public Object update(Long id, Object changes) { // troque Object por Carro quando implementar
        // TO DO: carregar existente (getById), copiar campos (marca, modelo, ano, problema, diagnostico) e salvar
        return null;
    }

    @Transactional
    public void delete(Long id) {
        // TO DO: garantir 404 se não existir (getById) e então carroDAO.deleteById(id)
    }
}
