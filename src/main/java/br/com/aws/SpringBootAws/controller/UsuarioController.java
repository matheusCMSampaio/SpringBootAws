package br.com.aws.SpringBootAws.controller;

import br.com.aws.SpringBootAws.dto.UsuarioDTO.UsuarioResponse;
import br.com.aws.SpringBootAws.dto.UsuarioDTO.UsuarioRequest;
import br.com.aws.SpringBootAws.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse criar(@RequestBody UsuarioRequest request) {
        return service.criar(request);
    }

    @GetMapping("/{id}")
    public UsuarioResponse buscar(@PathVariable String id) {
        return service.buscar(id);
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listar();
    }

    @PutMapping("/{id}")
    public UsuarioResponse update(@PathVariable String id, @Valid @RequestBody UsuarioRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable String id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
