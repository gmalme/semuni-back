package br.com.universidade.oficina.controller;

import br.com.universidade.oficina.model.Carro;
import br.com.universidade.oficina.service.CarroService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/carros")
@Validated
public class CarroController {

    private final CarroService service;

    public CarroController(CarroService service) {
        this.service = service;
    }

    // GET /api/carros
    @GetMapping
    public List<Carro> list() {
        return service.listAll();
    }

    // GET /api/carros/{id}
    @GetMapping("/{id}")
    public Carro get(@PathVariable Long id) {
        return service.getById(id);
    }

    // POST /api/carros
    @PostMapping
    public ResponseEntity<Carro> create(@Valid @RequestBody Carro carro) {
        Carro created = service.create(carro);
        return ResponseEntity
                .created(URI.create("/api/carros/" + created.getId()))
                .body(created);
    }

    // PUT /api/carros/{id}
    @PutMapping("/{id}")
    public Carro update(@PathVariable Long id,
                        @Valid @RequestBody Carro carro) {
        return service.update(id, carro);
    }

    // DELETE /api/carros/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
