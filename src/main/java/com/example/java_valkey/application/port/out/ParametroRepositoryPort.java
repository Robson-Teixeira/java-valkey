package com.example.java_valkey.application.port.out;

import com.example.java_valkey.domain.model.Parametro;

import java.util.List;

public interface ParametroRepositoryPort {

    List<Parametro> findAll();
}
