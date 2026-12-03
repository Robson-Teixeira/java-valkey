package com.example.java_valkey.application.port.out;

import com.example.java_valkey.domain.model.Parametro;

import java.util.List;
import java.util.Optional;

public interface ParametroCachePort {

    Optional<List<Parametro>> findAll();

    void saveAll(List<Parametro> parametros);
}
