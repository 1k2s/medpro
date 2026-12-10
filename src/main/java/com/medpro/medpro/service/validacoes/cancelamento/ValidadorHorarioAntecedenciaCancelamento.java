package com.medpro.medpro.service.validacoes.cancelamento;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosCancelamentoConsulta;
import com.medpro.medpro.repository.ConsultaRepository;

@Component
public class ValidadorHorarioAntecedenciaCancelamento implements ValidadorCancelamentoDeConsulta {

    @Autowired
    private ConsultaRepository repository;

    @Override
    public void validar(DadosCancelamentoConsulta dados) {
        var consulta = repository.getReferenceById(dados.idConsulta());
        var diferenca = Duration.between(LocalDateTime.now(), consulta.getData()).toHours();
        if (diferenca < 24) {
            throw new ValidacaoException("A consulta só pode ser cancelada com antecedência mínima de 24 horas.");
        }
    }

}
