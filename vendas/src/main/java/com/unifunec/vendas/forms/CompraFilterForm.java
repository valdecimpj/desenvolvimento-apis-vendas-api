package com.unifunec.vendas.forms;

import java.time.Instant;

import jakarta.annotation.Nullable;

public record CompraFilterForm(
        @Nullable Instant dataInicio,
        @Nullable Instant dataFim,
        @Nullable Integer codcliente) {

}
