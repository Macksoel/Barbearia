package com.barbearia.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.entity.Servico;

public interface ServicoRepository extends JpaRepository<Servico, Long> {
}
