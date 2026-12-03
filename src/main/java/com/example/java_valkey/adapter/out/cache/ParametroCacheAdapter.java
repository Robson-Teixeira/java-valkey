package com.example.java_valkey.adapter.out.cache;

import com.example.java_valkey.application.port.out.ParametroCachePort;
import com.example.java_valkey.domain.model.Parametro;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

@Component
public class ParametroCacheAdapter implements ParametroCachePort {

    private static final Logger log = LoggerFactory.getLogger(ParametroCacheAdapter.class);
    private static final String CACHE_KEY = "parametros:all";
    private static final Duration TTL = Duration.ofMinutes(1);

    private static final TypeReference<List<Parametro>> PARAMETRO_LIST_TYPE = new TypeReference<>() {
    };

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper = JsonMapper.builder().build();

    public ParametroCacheAdapter(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Optional<List<Parametro>> findAll() {
        try {
            String json = redisTemplate.opsForValue().get(CACHE_KEY);
            if (json == null || json.isBlank()) {
                return Optional.empty();
            }
            return Optional.of(objectMapper.readValue(json, PARAMETRO_LIST_TYPE));
        } catch (Exception ex) {
            log.warn("Falha ao consultar cache de parâmetros no Valkey; fallback para banco de dados", ex);
            return Optional.empty();
        }
    }

    @Override
    public void saveAll(List<Parametro> parametros) {
        try {
            String json = objectMapper.writeValueAsString(parametros);
            redisTemplate.opsForValue().set(CACHE_KEY, json, TTL);
        } catch (Exception ex) {
            log.warn("Falha ao persistir parâmetros no cache Valkey; aplicação continuará sem cache", ex);
        }
    }
}
