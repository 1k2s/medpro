package com.medpro.medpro.infra.exception;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
public class TratadorDeErros {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Void> tratarErro404() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<DadosErroValidacao>> tratarErro400(MethodArgumentNotValidException e) {
        var erros = e.getFieldErrors();
        return ResponseEntity.badRequest().body(erros.stream().map(DadosErroValidacao::new).toList());
    }

    @ExceptionHandler({ ValidacaoException.class, IllegalArgumentException.class })
    public ResponseEntity<DadosErro> tratarErroRegraDeNegocio(RuntimeException e) {
        return ResponseEntity.badRequest().body(new DadosErro(e.getMessage()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<DadosErro> tratarErroCorpoInvalido() {
        return ResponseEntity.badRequest().body(new DadosErro(
                "Corpo da requisição inválido. Verifique o formato dos campos (ex.: data yyyy-MM-ddTHH:mm, motivo PACIENTE_DESISTIU, MEDICO_CANCELOU ou OUTROS)."));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<DadosErro> tratarErroIntegridade(DataIntegrityViolationException e) {
        var causa = String.valueOf(e.getMostSpecificCause().getMessage());
        return ResponseEntity.badRequest().body(new DadosErro(mensagemDeIntegridade(causa)));
    }

    private String mensagemDeIntegridade(String causa) {
        if (causa.contains("uk_consultas_medico_horario"))
            return "Médico já possui outra consulta agendada nesse mesmo horário.";
        if (causa.contains("uk_consultas_paciente_dia"))
            return "Paciente já possui uma consulta agendada nesse dia.";
        if (causa.contains("_email_key"))
            return "E-mail já cadastrado.";
        if (causa.contains("medicos_crm_key"))
            return "CRM já cadastrado.";
        if (causa.contains("pacientes_cpf_key"))
            return "CPF já cadastrado.";
        return "Dados inválidos ou duplicados.";
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<DadosErro> tratarErro401() {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new DadosErro("Login ou senha inválidos"));
    }

    private record DadosErroValidacao(String campo, String mensagem) {

        public DadosErroValidacao(FieldError erro) {
            this(erro.getField(), erro.getDefaultMessage());
        }

    }

    private record DadosErro(String mensagem) {
    }

}
