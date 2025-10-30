package br.com.universidade.oficina.controller;

import br.com.universidade.oficina.model.Oficina;
import br.com.universidade.oficina.service.OficinaService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
@Validated
public class OficinaController {

    private final OficinaService service;

    public OficinaController(OficinaService service) {
        this.service = service;
    }

    // GET /api/oficinas
    @GetMapping
    public List<Oficina> list() {
        return service.listAll();
    }

    // GET /api/oficinas/{id}
    @GetMapping("/{id}")
    public Oficina get(@PathVariable Long id) {
        return service.getById(id);
    }

    // POST /api/oficinas
    @PostMapping
    public ResponseEntity<Oficina> create(@Valid @RequestBody Oficina oficina) {
        Oficina created = service.create(oficina);
        return ResponseEntity
                .created(URI.create("/api/oficinas/" + created.getId()))
                .body(created);
    }

    // PUT /api/oficinas/{id}
    @PutMapping("/{id}")
    public Oficina update(@PathVariable Long id,
                          @Valid @RequestBody Oficina oficina) {
        return service.update(id, oficina);
    }

    // DELETE /api/oficinas/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
