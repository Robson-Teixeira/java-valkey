package com.example.java_valkey.adapter.in.lifecycle;

import com.example.java_valkey.application.port.in.ParametroUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class ParametroCacheWarmupRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(ParametroCacheWarmupRunner.class);

    private final ParametroUseCase parametroUseCase;

    public ParametroCacheWarmupRunner(ParametroUseCase parametroUseCase) {
        this.parametroUseCase = parametroUseCase;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            int total = parametroUseCase.listarParametros(null).size();
            log.info("Warmup do cache de parâmetros concluído: {} registros carregados", total);
        } catch (RuntimeException ex) {
            log.warn("Warmup do cache de parâmetros falhou; a aplicação continuará normalmente", ex);
        }
    }
}
