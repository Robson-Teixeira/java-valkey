package com.example.java_valkey.application.port.in;

import com.example.java_valkey.domain.model.ContratoDetalhe;

public interface ContratoUseCase {

    ContratoDetalhe consultarContrato(String numeroContrato);
}
