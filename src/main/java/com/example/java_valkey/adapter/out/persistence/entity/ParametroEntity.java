package com.example.java_valkey.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "parametros")
public class ParametroEntity {

    @Id
    private Long id;

    @Column(name = "produto_id", nullable = false)
    private Long produtoId;

    @Column(name = "sigla_produto", nullable = false, length = 10)
    private String siglaProduto;

    @Column(nullable = false, length = 200)
    private String descritivo;

    @Column(nullable = false, length = 50)
    private String tipo;

    @Column(nullable = false, length = 500)
    private String valor;

    protected ParametroEntity() {
    }

    public ParametroEntity(Long id, Long produtoId, String siglaProduto, String descritivo, String tipo, String valor) {
        this.id = id;
        this.produtoId = produtoId;
        this.siglaProduto = siglaProduto;
        this.descritivo = descritivo;
        this.tipo = tipo;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public String getSiglaProduto() {
        return siglaProduto;
    }

    public String getDescritivo() {
        return descritivo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getValor() {
        return valor;
    }
}
