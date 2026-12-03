package com.example.java_valkey.adapter.in.web.dto;

import com.example.java_valkey.domain.model.Parametro;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Parâmetro de produto")
public record ParametroResponse(

        @Schema(description = "Identificador do parâmetro", example = "1")
        Long id,

        @Schema(description = "Sigla do produto", example = "UG", allowableValues = {"UG", "LY"})
        String siglaProduto,

        @Schema(description = "Descritivo do parâmetro", example = "Taxa de juros")
        String descritivo,

        @Schema(description = "Tipo do parâmetro", example = "TAXA")
        String tipo,

        @Schema(description = "Valor do parâmetro", example = "1.99")
        String valor) {

    public static ParametroResponse from(Parametro parametro) {
        return new ParametroResponse(
                parametro.id(),
                parametro.siglaProduto(),
                parametro.descritivo(),
                parametro.tipo(),
                parametro.valor());
    }
}
