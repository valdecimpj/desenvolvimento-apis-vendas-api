package com.unifunec.vendas.forms;

public record ProdutoFilterForm(
        String nomeproduto,
        Integer codtipo,
        Integer codmarca,
        Integer codfornecedor,
        Double valorMin,
        Double valorMax,
        Double quantidadeMin,
        Double quantidadeMax) {

}
