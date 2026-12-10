package com.medpro.medpro.service.validacoes.agendamento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.repository.ConsultaRepository;

@Component
public class ValidadorPacienteSemOutraConsultaNoDia implements ValidadorAgendamentoDeConsulta {

    @Autowired
    private ConsultaRepository repository;

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        var inicioDoDia = dados.data().toLocalDate().atStartOfDay();
        var fimDoDia = inicioDoDia.plusDays(1).minusNanos(1000);
        if (repository.existsByPacienteIdAndDataBetweenAndMotivoCancelamentoIsNull(dados.idPaciente(), inicioDoDia,
                fimDoDia)) {
            throw new ValidacaoException("Paciente já possui uma consulta agendada nesse dia.");
        }
    }

}
