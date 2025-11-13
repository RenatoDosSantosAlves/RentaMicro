package com.rentamicro.contratos_api.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "contratos")
@Data

public class Contrato {

    @Id
    private Long id;

    @Column(nullable=false)
    private String nomeCliente;

    @Column(nullable=false)
    private String numeroContrato;

    //Simula o valor do ativo (base para o calculo de rentabilidade/risco)
    @Column(nullable=false, precision=10, scale=2)
    private BigDecimal valorAtivo;

    @Column(nullable=false)
    private LocalDate dataInicio;

    //Fator de risco
    @Column(precision=5, scale=2)
    private BigDecimal fatorRisco;

    //Rentabilidade calculada
    @Column(precision=10, scale=2)
    private BigDecimal rentabilidadeCalculada;

}