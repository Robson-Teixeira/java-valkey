package com.example.java_valkey.adapter.out.persistence;

import com.example.java_valkey.adapter.out.persistence.entity.ParametroEntity;
import com.example.java_valkey.adapter.out.persistence.repository.ParametroJpaRepository;
import com.example.java_valkey.application.port.out.ParametroRepositoryPort;
import com.example.java_valkey.domain.model.Parametro;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ParametroRepositoryAdapter implements ParametroRepositoryPort {

    private final ParametroJpaRepository jpaRepository;

    public ParametroRepositoryAdapter(ParametroJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Parametro> findAll() {
        return jpaRepository.findAll().stream()
                .map(ParametroRepositoryAdapter::toDomain)
                .toList();
    }

    private static Parametro toDomain(ParametroEntity entity) {
        return new Parametro(
                entity.getId(),
                entity.getProdutoId(),
                entity.getSiglaProduto(),
                entity.getDescritivo(),
                entity.getTipo(),
                entity.getValor());
    }
}
