package com.unifunec.vendas.forms;

import jakarta.annotation.Nullable;

public record FornecedorFilterForm(
        @Nullable String nomefornecedor,
        @Nullable Integer codrua,
        @Nullable Integer codbairro,
        @Nullable Integer codcep,
        @Nullable Integer codcidade) {

}
