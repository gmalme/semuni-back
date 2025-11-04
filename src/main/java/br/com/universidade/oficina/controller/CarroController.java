package br.com.universidade.oficina.controller;

// import br.com.universidade.oficina.model.Carro;
// import br.com.universidade.oficina.service.CarroService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.net.URI;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/carros")
@Validated
public class CarroController {

    // private final CarroService service;

    // TO DO: injetar CarroService via construtor
    // public CarroController(CarroService service) { this.service = service; }

    // GET /api/carros
    @GetMapping
    public List<?> list() { // troque ? por Carro quando implementar
        // TO DO: delegar para service.listAll()
        return Collections.emptyList();
    }

    // GET /api/carros/{id}
    @GetMapping("/{id}")
    public Object get(@PathVariable Long id) { // troque Object por Carro quando implementar
        // TO DO: delegar para service.getById(id)
        return null;
    }

    // POST /api/carros
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Object carro) { // troque Object por Carro quando implementar
        // TO DO: delegar para service.create(carro),
        //        retornar 201 com Location "/api/carros/{id}" e o body com o Carro criado
        // Exemplo quando implementar:
        // Carro created = service.create(carro);
        // return ResponseEntity.created(URI.create("/api/carros/" + created.getId())).body(created);
        return null;
    }

    // PUT /api/carros/{id}
    @PutMapping("/{id}")
    public Object update(@PathVariable Long id, @Valid @RequestBody Object carro) { // troque Object por Carro quando implementar
        // TO DO: delegar para service.update(id, carro)
        return null;
    }

    // DELETE /api/carros/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        // TO DO: delegar para service.delete(id) e retornar 204
        return null;
    }
}
