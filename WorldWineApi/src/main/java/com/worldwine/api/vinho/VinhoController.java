package com.worldwine.api.vinho;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin
@RestController
@RequestMapping("/wines")
public class VinhoController {

    private final VinhoService vinhoService;

    public VinhoController(VinhoService service) {
        this.vinhoService = service;
    }

    // GET /wines ou GET /wines?category=red&limit=10
    @GetMapping("")
    @JsonView(Views.Resumo.class)
    public List<Vinho> listar(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer limit) {
        return this.vinhoService.list(category, limit);
    }

    // GET /wines/1
    @GetMapping("/{id:\\d+}")
    @JsonView(Views.Detalhe.class)
    public ResponseEntity<Vinho> buscar(@PathVariable Long id) {
        return ResponseEntity.of(
                this.vinhoService.findById(id)
        );
    }

    // POST /wines
    @PostMapping("")
    public ResponseEntity<Vinho> criar(@RequestBody Vinho novo) {
        Vinho salvo = this.vinhoService.save(novo);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salvo.getId())
                .toUri();
        return ResponseEntity.created(location).body(salvo);
    }

    // DELETE /wines/1
    @DeleteMapping("/{id:\\d+}")
    public ResponseEntity<Vinho> remover(@PathVariable Long id) {
        Vinho removido = this.vinhoService.remove(id);
        return removido != null
                ? ResponseEntity.ok(removido)
                : ResponseEntity.notFound().build();
    }
}
