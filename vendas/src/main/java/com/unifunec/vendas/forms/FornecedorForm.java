package com.unifunec.vendas.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FornecedorForm(
        @NotNull Integer codfornecedor,
        @NotBlank String nomefornecedor,
        @NotBlank String telefonefornecedor,
        @NotNull @Email String emailfornecedor,
        @NotNull Integer codrua,
        @NotNull Integer codbairro,
        @NotNull Integer codcep,
        @NotNull Integer codcidade) {

}
