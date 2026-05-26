package com.unifunec.vendas.forms;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NewProdutoForm(
        @NotBlank String nomeproduto,
        @NotNull Integer codtipo,
        @NotNull Integer codmarca,
        @NotNull Double quantidade,
        @NotNull Double valor,
        @NotNull Integer codfornecedor) {

}
