package com.unifunec.vendas.forms;

import jakarta.validation.constraints.NotNull;

public record TipoForm(
        @NotNull Integer id,
        @NotNull String nome) {

}
