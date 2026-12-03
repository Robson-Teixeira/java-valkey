package com.example.java_valkey.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Contrato(
        String numeroContrato,
        Long produtoId,
        BigDecimal saldoDevedor,
        String nomeCliente,
        LocalDate dataVencimentoParcela,
        LocalDate dataConclusaoPrevista,
        BigDecimal taxaJuros,
        BigDecimal valorParcela,
        Integer quantidadeParcelas) {
}
