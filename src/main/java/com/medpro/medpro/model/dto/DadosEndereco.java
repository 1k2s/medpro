package com.medpro.medpro.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record DadosEndereco(
    @NotBlank String logradouro,
    @NotBlank String bairro,
    @NotBlank @Pattern(regexp = "\\d{8}") String cep,
    @NotBlank String cidade,
    @NotBlank @Size(min = 2, max = 2, message = "deve ter 2 letras") String uf,
    String numero,
    String complemento
) {

}
