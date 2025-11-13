package com.rentamicro.contratos_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;

@Data
public class ContratoDTO {
    private Long id;
    private String nomeCliente;
    private String numeroContrato;
    private BigDecimal valorAtivo;
    private LocalDate dataInicio;
    private BigDecimal fatorRisco;
    private BigDecimal rentabilidadeCalculada;
}
