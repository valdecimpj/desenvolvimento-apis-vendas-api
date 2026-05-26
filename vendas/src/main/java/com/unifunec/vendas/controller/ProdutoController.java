package com.unifunec.vendas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unifunec.vendas.forms.NewProdutoForm;
import com.unifunec.vendas.forms.ProdutoFilterForm;
import com.unifunec.vendas.forms.ProdutoForm;
import com.unifunec.vendas.models.Produto;
import com.unifunec.vendas.service.ProdutoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/{id}")
    public Produto getProdutoById(@PathVariable Long id) {
        return produtoService.buscarProdutoPorId(id);
    }

    @GetMapping("")
    public List<Produto> listarProdutos(ProdutoFilterForm filterForm) {
        return produtoService.listarProdutos(filterForm);
    }

    @PostMapping("")
    public Produto salvarProduto(@Valid @RequestBody NewProdutoForm produtoForm) {
        return produtoService.salvarProduto(produtoForm);
    }

    @PutMapping("")
    public Produto atualizarProduto(@Valid @RequestBody ProdutoForm produtoForm) {
        return produtoService.atualizarProduto(produtoForm);
    }

    @DeleteMapping("/{id}")
    public void excluirProduto(@PathVariable("id") Long id) {
        produtoService.excluirProduto(id);
    }
}
