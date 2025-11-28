package com.barbearia.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.barbearia.entity.Servico;
import com.barbearia.repository.ServicoRepository;

@RestController
@RequestMapping("/servicos")
public class ServicoController {
    private final ServicoRepository servicoRepository;

    public ServicoController(ServicoRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    @GetMapping
    public List<Servico> listar() {
        return servicoRepository.findAll();
    }

    @PostMapping
    public Servico salvar(@RequestBody Servico servico) {
        return servicoRepository.save(servico);
    }
}

