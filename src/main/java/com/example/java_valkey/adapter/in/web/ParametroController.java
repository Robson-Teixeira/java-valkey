package com.example.java_valkey.adapter.in.web;

import com.example.java_valkey.adapter.in.web.dto.ParametroResponse;
import com.example.java_valkey.application.port.in.ParametroUseCase;
import com.example.java_valkey.domain.model.Parametro;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/parametros")
@Tag(name = "Parâmetros", description = "Consulta de parâmetros de produtos (UG, LY)")
public class ParametroController {

    private final ParametroUseCase parametroUseCase;

    public ParametroController(ParametroUseCase parametroUseCase) {
        this.parametroUseCase = parametroUseCase;
    }

    @GetMapping
    @Operation(summary = "Lista parâmetros",
            description = "Retorna os parâmetros dos produtos. Quando siglaProduto é informada, filtra apenas o produto indicado.")
    public ResponseEntity<List<ParametroResponse>> listar(
            @Parameter(description = "Sigla do produto (UG, LY). Opcional: retorna todos quando omitida.")
            @RequestParam(required = false) String siglaProduto) {

        List<ParametroResponse> response = parametroUseCase.listarParametros(siglaProduto).stream()
                .map(ParametroResponse::from)
                .toList();
        return ResponseEntity.ok(response);
    }
}
