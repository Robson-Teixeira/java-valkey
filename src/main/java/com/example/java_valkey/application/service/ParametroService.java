package com.example.java_valkey.application.service;

import com.example.java_valkey.application.port.in.ParametroUseCase;
import com.example.java_valkey.application.port.out.ParametroCachePort;
import com.example.java_valkey.application.port.out.ParametroRepositoryPort;
import com.example.java_valkey.domain.model.Parametro;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class ParametroService implements ParametroUseCase {

    private static final Logger log = LoggerFactory.getLogger(ParametroService.class);

    private final ParametroCachePort cachePort;
    private final ParametroRepositoryPort repositoryPort;

    public ParametroService(ParametroCachePort cachePort, ParametroRepositoryPort repositoryPort) {
        this.cachePort = cachePort;
        this.repositoryPort = repositoryPort;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Parametro> listarParametros(String siglaProduto) {
        List<Parametro> parametros = cachePort.findAll()
                .orElseGet(this::carregarDoBancoEPersistirNoCache);

        if (siglaProduto == null || siglaProduto.isBlank()) {
            return parametros;
        }
        String sigla = siglaProduto.trim().toUpperCase(Locale.ROOT);
        return parametros.stream()
                .filter(p -> sigla.equalsIgnoreCase(p.siglaProduto()))
                .toList();
    }

    private List<Parametro> carregarDoBancoEPersistirNoCache() {
        log.info("Cache de parâmetros não disponível; consultando banco de dados (fallback)");
        List<Parametro> parametros = repositoryPort.findAll();
        try {
            cachePort.saveAll(parametros);
        } catch (RuntimeException ex) {
            log.warn("Falha ao persistir parâmetros no cache; resposta será servida sem cache", ex);
        }
        return parametros;
    }
}
