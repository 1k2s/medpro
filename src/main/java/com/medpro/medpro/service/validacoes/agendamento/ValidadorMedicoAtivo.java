package com.medpro.medpro.service.validacoes.agendamento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.medpro.medpro.infra.exception.ValidacaoException;
import com.medpro.medpro.model.dto.DadosAgendamentoConsulta;
import com.medpro.medpro.repository.MedicoRepository;

@Component
public class ValidadorMedicoAtivo implements ValidadorAgendamentoDeConsulta {

    @Autowired
    private MedicoRepository repository;

    @Override
    public void validar(DadosAgendamentoConsulta dados) {
        if (dados.idMedico() == null) {
            return; // médico será escolhido aleatoriamente entre os ativos
        }
        var medico = repository.findById(dados.idMedico());
        if (medico.isPresent() && !Boolean.TRUE.equals(medico.get().getAtivo())) {
            throw new ValidacaoException("Consulta não pode ser agendada com médico inativo.");
        }
    }

}
