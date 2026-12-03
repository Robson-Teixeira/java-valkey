package com.example.java_valkey.adapter.in.web.dto;

import com.example.java_valkey.domain.model.ContratoDetalhe;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Dados de um contrato de crédito pessoal")
public record ContratoResponse(

        @Schema(description = "Número do contrato", example = "CT-2026-0001")
        String numeroContrato,

        @Schema(description = "Saldo devedor", example = "15230.75")
        BigDecimal saldoDevedor,

        @Schema(description = "Nome do cliente", example = "Maria Silva")
        String nomeCliente,

        @Schema(description = "Data de vencimento da parcela", example = "2026-12-10")
        LocalDate dataVencimentoParcela,

        @Schema(description = "Data prevista de conclusão", example = "2027-11-10")
        LocalDate dataConclusaoPrevista,

        @Schema(description = "Taxa de juros", example = "1.9900")
        BigDecimal taxaJuros,

        @Schema(description = "Valor da parcela", example = "350.00")
        BigDecimal valorParcela,

        @Schema(description = "Quantidade de parcelas", example = "36")
        Integer quantidadeParcelas,

        @Schema(description = "Sigla do produto vinculada ao contrato", example = "UG")
        String siglaProduto) {

    public static ContratoResponse from(ContratoDetalhe detalhe) {
        return new ContratoResponse(
                detalhe.numeroContrato(),
                detalhe.saldoDevedor(),
                detalhe.nomeCliente(),
                detalhe.dataVencimentoParcela(),
                detalhe.dataConclusaoPrevista(),
                detalhe.taxaJuros(),
                detalhe.valorParcela(),
                detalhe.quantidadeParcelas(),
                detalhe.siglaProduto());
    }
}
