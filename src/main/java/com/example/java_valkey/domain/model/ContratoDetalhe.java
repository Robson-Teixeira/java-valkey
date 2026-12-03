package com.example.java_valkey.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratoDetalhe(
        String numeroContrato,
        Long produtoId,
        String siglaProduto,
        BigDecimal saldoDevedor,
        String nomeCliente,
        LocalDate dataVencimentoParcela,
        LocalDate dataConclusaoPrevista,
        BigDecimal taxaJuros,
        BigDecimal valorParcela,
        Integer quantidadeParcelas) {
}
