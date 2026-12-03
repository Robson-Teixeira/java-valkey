package com.example.java_valkey.domain.model;

public record Parametro(
        Long id,
        Long produtoId,
        String siglaProduto,
        String descritivo,
        String tipo,
        String valor) {
}
