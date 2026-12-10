package com.medpro.medpro.model.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonAlias;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

public record DadosAgendamentoConsulta(
    @JsonAlias("medicoId") Long idMedico,
    @NotNull @JsonAlias("pacienteId") Long idPaciente,
    @NotNull @Future LocalDateTime data
) {

}
