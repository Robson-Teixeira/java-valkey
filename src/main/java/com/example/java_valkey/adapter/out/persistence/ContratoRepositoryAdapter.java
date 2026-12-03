package com.example.java_valkey.adapter.out.persistence;

import com.example.java_valkey.adapter.out.persistence.entity.ContratoEntity;
import com.example.java_valkey.adapter.out.persistence.repository.ContratoJpaRepository;
import com.example.java_valkey.application.port.out.ContratoRepositoryPort;
import com.example.java_valkey.domain.model.Contrato;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ContratoRepositoryAdapter implements ContratoRepositoryPort {

    private final ContratoJpaRepository jpaRepository;

    public ContratoRepositoryAdapter(ContratoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Contrato> findByNumeroContrato(String numeroContrato) {
        return jpaRepository.findById(numeroContrato)
                .map(ContratoRepositoryAdapter::toDomain);
    }

    private static Contrato toDomain(ContratoEntity entity) {
        return new Contrato(
                entity.getNumeroContrato(),
                entity.getProdutoId(),
                entity.getSaldoDevedor(),
                entity.getNomeCliente(),
                entity.getDataVencimentoParcela(),
                entity.getDataConclusaoPrevista(),
                entity.getTaxaJuros(),
                entity.getValorParcela(),
                entity.getQuantidadeParcelas());
    }
}
