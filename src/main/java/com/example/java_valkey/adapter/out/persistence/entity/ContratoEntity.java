package com.example.java_valkey.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "contratos")
public class ContratoEntity {

    @Id
    @Column(name = "numero_contrato", length = 30)
    private String numeroContrato;

    @Column(name = "produto_id", nullable = false)
    private Long produtoId;

    @Column(name = "saldo_devedor", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoDevedor;

    @Column(name = "nome_cliente", nullable = false, length = 200)
    private String nomeCliente;

    @Column(name = "data_vencimento_parcela", nullable = false)
    private LocalDate dataVencimentoParcela;

    @Column(name = "data_conclusao_prevista", nullable = false)
    private LocalDate dataConclusaoPrevista;

    @Column(name = "taxa_juros", nullable = false, precision = 8, scale = 4)
    private BigDecimal taxaJuros;

    @Column(name = "valor_parcela", nullable = false, precision = 15, scale = 2)
    private BigDecimal valorParcela;

    @Column(name = "quantidade_parcelas", nullable = false)
    private Integer quantidadeParcelas;

    protected ContratoEntity() {
    }

    public ContratoEntity(String numeroContrato, Long produtoId, BigDecimal saldoDevedor, String nomeCliente,
                           LocalDate dataVencimentoParcela, LocalDate dataConclusaoPrevista, BigDecimal taxaJuros,
                           BigDecimal valorParcela, Integer quantidadeParcelas) {
        this.numeroContrato = numeroContrato;
        this.produtoId = produtoId;
        this.saldoDevedor = saldoDevedor;
        this.nomeCliente = nomeCliente;
        this.dataVencimentoParcela = dataVencimentoParcela;
        this.dataConclusaoPrevista = dataConclusaoPrevista;
        this.taxaJuros = taxaJuros;
        this.valorParcela = valorParcela;
        this.quantidadeParcelas = quantidadeParcelas;
    }

    public String getNumeroContrato() {
        return numeroContrato;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public BigDecimal getSaldoDevedor() {
        return saldoDevedor;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public LocalDate getDataVencimentoParcela() {
        return dataVencimentoParcela;
    }

    public LocalDate getDataConclusaoPrevista() {
        return dataConclusaoPrevista;
    }

    public BigDecimal getTaxaJuros() {
        return taxaJuros;
    }

    public BigDecimal getValorParcela() {
        return valorParcela;
    }

    public Integer getQuantidadeParcelas() {
        return quantidadeParcelas;
    }
}
