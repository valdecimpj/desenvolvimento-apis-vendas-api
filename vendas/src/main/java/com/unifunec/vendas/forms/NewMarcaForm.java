package com.unifunec.vendas.forms;

import jakarta.validation.constraints.NotBlank;

public record NewMarcaForm(
        @NotBlank String nome) {

}
