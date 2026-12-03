package com.example.java_valkey.application.port.in;

import com.example.java_valkey.domain.model.Parametro;

import java.util.List;

public interface ParametroUseCase {

    List<Parametro> listarParametros(String siglaProduto);
}
