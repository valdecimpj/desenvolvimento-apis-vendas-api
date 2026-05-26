package com.unifunec.vendas.forms;

import jakarta.annotation.Nullable;

public record ClienteFilterForm(
        @Nullable String nomecliente,
        @Nullable Integer codsexo,
        @Nullable Integer codrua,
        @Nullable Integer codbairro,
        @Nullable Integer codcep,
        @Nullable Integer codcidade) {

}
