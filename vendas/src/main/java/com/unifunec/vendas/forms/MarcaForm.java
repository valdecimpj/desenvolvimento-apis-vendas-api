package com.unifunec.vendas.forms;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MarcaForm(
        @NotNull Integer id,
        @NotBlank String nome) {

}
