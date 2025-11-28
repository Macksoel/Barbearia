package com.barbearia.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.entity.Agendamento;
import com.barbearia.repository.AgendamentoRepository;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository) {
        this.agendamentoRepository = agendamentoRepository;
    }

    public List<Agendamento> listarTodos() {
        return agendamentoRepository.findAll();
    }

    public List<Agendamento> listarConfirmados() {
        return agendamentoRepository.findByStatus("CONFIRMADO");
    }

    public Agendamento salvar(Agendamento agendamento) {
        return agendamentoRepository.save(agendamento);
    }

    public Agendamento confirmar(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
        agendamento.setStatus("CONFIRMADO");
        return agendamentoRepository.save(agendamento);
    }
}