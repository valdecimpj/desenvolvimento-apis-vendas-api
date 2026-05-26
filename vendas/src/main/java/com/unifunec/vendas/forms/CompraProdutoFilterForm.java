package com.unifunec.vendas.forms;

import java.time.Instant;

import jakarta.annotation.Nullable;

public record CompraProdutoFilterForm(
        @Nullable Long codcompra,
        @Nullable Long codproduto,
        @Nullable Instant dataInicio,
        @Nullable Instant dataFim,
        @Nullable Integer codcliente) {

}
