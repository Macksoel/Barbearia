package com.barbearia.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.entity.Agendamento;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByStatus(String status);
}
