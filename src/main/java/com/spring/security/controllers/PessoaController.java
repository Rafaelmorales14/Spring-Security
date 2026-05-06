package com.spring.security.controllers;

import com.spring.security.models.PessoaModel;
import com.spring.security.services.PessoaService;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping(path = "/pessoas")
public class PessoaController {

    private final PessoaService service;

    public PessoaController(PessoaService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<PessoaModel> post(@RequestBody PessoaModel pessoaModel) {
        PessoaModel request = service.post(pessoaModel);
        URI uri = ServletUriComponentsBuilder.
                fromCurrentRequest().
                path("/{id}").
                buildAndExpand(request.getId()).
                toUri();

        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<PessoaModel>> getAll() {
        List<PessoaModel> pessoas = service.getAll();

        return ResponseEntity.ok().body(pessoas);
    }
}
