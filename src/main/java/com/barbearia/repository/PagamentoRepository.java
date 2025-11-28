package com.barbearia.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.entity.Pagamento;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
}
