package com.spring.security.services;

import com.spring.security.models.PessoaModel;
import com.spring.security.repositories.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    private final PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    public List<PessoaModel> getAll() {
        return repository.findAll();
    }

    public PessoaModel post(PessoaModel pessoaModel) {
        return repository.save(pessoaModel);
    }

}
