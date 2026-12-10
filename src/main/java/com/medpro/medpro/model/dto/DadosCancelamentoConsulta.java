package com.medpro.medpro.model.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.medpro.medpro.enums.MotivoCancelamento;

import jakarta.validation.constraints.NotNull;

public record DadosCancelamentoConsulta(
    @NotNull @JsonAlias("consultaId") Long idConsulta,
    @NotNull MotivoCancelamento motivo
) {

}
