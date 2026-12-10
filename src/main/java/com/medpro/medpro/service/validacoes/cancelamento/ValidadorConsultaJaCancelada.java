package com.medpro.medpro.service.validacoes.cancelamento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosCancelamentoConsulta;
import com.medpro.medpro.repository.ConsultaRepository;

@Component
public class ValidadorConsultaJaCancelada implements ValidadorCancelamentoDeConsulta {

    @Autowired
    private ConsultaRepository repository;

    @Override
    public void validar(DadosCancelamentoConsulta dados) {
        if (repository.getReferenceById(dados.idConsulta()).isCancelada()) {
            throw new ValidacaoException("Consulta já está cancelada.");
        }
    }

}
