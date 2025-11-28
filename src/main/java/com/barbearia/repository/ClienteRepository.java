package com.barbearia.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.barbearia.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}