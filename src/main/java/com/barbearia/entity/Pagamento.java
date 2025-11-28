package com.barbearia.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pagamentos")
public class Pagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "agendamento_id")
    private Agendamento agendamento;

    @Column(name = "valor_pago")
    private Double valorPago;

    @Column(name = "forma_pagamento")
    private String formaPagamento;

    @Column(name = "data_pagamento")
    private LocalDateTime dataPagamento;


    public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public Agendamento getAgendamento() {
    return agendamento;
}

public void setAgendamento(Agendamento agendamento) {
    this.agendamento = agendamento;
}

public Double getValorPago() {
    return valorPago;
}

public void setValorPago(Double valorPago) {
    this.valorPago = valorPago;
}

public String getFormaPagamento() {
    return formaPagamento;
}

public void setFormaPagamento(String formaPagamento) {
    this.formaPagamento = formaPagamento;
}

public LocalDateTime getDataPagamento() {
    return dataPagamento;
}

public void setDataPagamento(LocalDateTime dataPagamento) {
    this.dataPagamento = dataPagamento;
}

    public Pagamento() {
}

}

    

