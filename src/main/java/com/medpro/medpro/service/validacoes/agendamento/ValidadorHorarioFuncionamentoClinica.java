package com.medpro.medpro.service.validacoes.agendamento;

import java.time.DayOfWeek;
import java.time.LocalTime;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;

/** Clínica funciona de segunda a sábado, das 07:00 às 19:00. */
@Component
public class ValidadorHorarioFuncionamentoClinica implements ValidadorAgendamentoDeConsulta {

    private static final LocalTime ABERTURA = LocalTime.of(7, 0);
    private static final LocalTime FECHAMENTO = LocalTime.of(19, 0);

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        var data = dados.data();
        var domingo = data.getDayOfWeek() == DayOfWeek.SUNDAY;
        var inicio = data.toLocalTime();
        var termino = inicio.plusHours(ValidadorDuracaoConsulta.DURACAO_EM_HORAS);
        var foraDoHorario = inicio.isBefore(ABERTURA) || termino.isAfter(FECHAMENTO) || termino.isBefore(inicio);
        if (domingo || foraDoHorario) {
            throw new ValidacaoException(
                    "Consulta fora do horário de funcionamento da clínica (segunda a sábado, das 07:00 às 19:00).");
        }
    }

}
