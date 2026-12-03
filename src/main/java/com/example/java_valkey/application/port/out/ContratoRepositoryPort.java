package com.example.java_valkey.application.port.out;

import com.example.java_valkey.domain.model.Contrato;

import java.util.Optional;

public interface ContratoRepositoryPort {

    Optional<Contrato> findByNumeroContrato(String numeroContrato);
}
