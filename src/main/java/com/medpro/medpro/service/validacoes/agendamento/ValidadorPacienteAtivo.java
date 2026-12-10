package com.medpro.medpro.service.validacoes.agendamento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.repository.PacienteRepository;

@Component
public class ValidadorPacienteAtivo implements ValidadorAgendamentoDeConsulta {

    @Autowired
    private PacienteRepository repository;

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        var paciente = repository.findById(dados.idPaciente());
        if (paciente.isPresent() && !Boolean.TRUE.equals(paciente.get().getAtivo())) {
            throw new ValidacaoException("Consulta não pode ser agendada com paciente inativo.");
        }
    }

}
