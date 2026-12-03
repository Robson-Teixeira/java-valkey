package com.example.java_valkey.application.service;

import com.example.java_valkey.application.exception.RecursoNaoEncontradoException;
import com.example.java_valkey.application.port.in.ContratoUseCase;
import com.example.java_valkey.application.port.in.ParametroUseCase;
import com.example.java_valkey.application.port.out.ContratoRepositoryPort;
import com.example.java_valkey.domain.model.Contrato;
import com.example.java_valkey.domain.model.ContratoDetalhe;
import com.example.java_valkey.domain.model.Parametro;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContratoService implements ContratoUseCase {

    private final ContratoRepositoryPort contratoRepositoryPort;
    private final ParametroUseCase parametroUseCase;

    public ContratoService(ContratoRepositoryPort contratoRepositoryPort, ParametroUseCase parametroUseCase) {
        this.contratoRepositoryPort = contratoRepositoryPort;
        this.parametroUseCase = parametroUseCase;
    }

    @Override
    @Transactional(readOnly = true)
    public ContratoDetalhe consultarContrato(String numeroContrato) {
        Contrato contrato = contratoRepositoryPort.findByNumeroContrato(numeroContrato)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Contrato não encontrado: " + numeroContrato));

        String siglaProduto = resolverSiglaProduto(contrato.produtoId());

        return new ContratoDetalhe(
                contrato.numeroContrato(),
                contrato.produtoId(),
                siglaProduto,
                contrato.saldoDevedor(),
                contrato.nomeCliente(),
                contrato.dataVencimentoParcela(),
                contrato.dataConclusaoPrevista(),
                contrato.taxaJuros(),
                contrato.valorParcela(),
                contrato.quantidadeParcelas());
    }

    private String resolverSiglaProduto(Long produtoId) {
        List<Parametro> parametros = parametroUseCase.listarParametros(null);
        return parametros.stream()
                .filter(p -> produtoId.equals(p.produtoId()))
                .map(Parametro::siglaProduto)
                .findFirst()
                .orElse(null);
    }
}
