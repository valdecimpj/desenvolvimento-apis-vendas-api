package com.unifunec.vendas.forms;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClienteForm(
        @NotNull Integer codcliente,
        @NotBlank String nomecliente,
        @NotNull Integer codsexo,
        @NotNull Integer codrua,
        @NotNull Integer codbairro,
        @NotNull Integer codcep,
        @NotNull Integer codcidade) {

}
