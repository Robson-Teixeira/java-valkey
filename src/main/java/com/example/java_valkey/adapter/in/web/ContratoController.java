package com.example.java_valkey.adapter.in.web;

import com.example.java_valkey.adapter.in.web.dto.ContratoResponse;
import com.example.java_valkey.application.port.in.ContratoUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/contratos")
@Tag(name = "Contratos", description = "Consulta de contratos de crédito pessoal")
public class ContratoController {

    private final ContratoUseCase contratoUseCase;

    public ContratoController(ContratoUseCase contratoUseCase) {
        this.contratoUseCase = contratoUseCase;
    }

    @GetMapping("/{numeroContrato}")
    @Operation(summary = "Consulta contrato",
            description = "Retorna os dados do contrato de crédito pessoal, incluindo a sigla do produto resolvida a partir dos parâmetros.")
    public ResponseEntity<ContratoResponse> consultar(
            @Parameter(description = "Número do contrato de crédito pessoal", example = "CT-2026-0001")
            @PathVariable String numeroContrato) {

        return ResponseEntity.ok(ContratoResponse.from(contratoUseCase.consultarContrato(numeroContrato)));
    }
}
