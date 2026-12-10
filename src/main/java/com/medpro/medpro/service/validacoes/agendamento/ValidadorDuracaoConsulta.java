package com.medpro.medpro.service.validacoes.agendamento;

import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;

/**
 * Cada consulta dura exatamente 1 hora: os horários são blocos de hora cheia
 * (07:00, 08:00, ..., 18:00), garantindo que consultas não se sobreponham.
 */
@Component
public class ValidadorDuracaoConsulta implements ValidadorAgendamentoDeConsulta {

    public static final int DURACAO_EM_HORAS = 1;

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        var data = dados.data();
        if (data.getMinute() != 0 || data.getSecond() != 0 || data.getNano() != 0) {
            throw new ValidacaoException(
                    "As consultas têm duração fixa de 1 hora e devem iniciar em hora cheia (ex.: 10:00).");
        }
    }

}
