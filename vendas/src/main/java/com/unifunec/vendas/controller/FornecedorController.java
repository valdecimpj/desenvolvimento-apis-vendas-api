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

import com.unifunec.vendas.forms.FornecedorFilterForm;
import com.unifunec.vendas.forms.FornecedorForm;
import com.unifunec.vendas.forms.NewFornecedorForm;
import com.unifunec.vendas.models.Fornecedor;
import com.unifunec.vendas.service.FornecedorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {
    private final FornecedorService fornecedorService;

    public FornecedorController(FornecedorService fornecedorService) {
        this.fornecedorService = fornecedorService;
    }

    @GetMapping("")
    public List<Fornecedor> listarFornecedores(FornecedorFilterForm filterForm) {
        return fornecedorService.listarFornecedores(filterForm);
    }

    @GetMapping("/{id}")
    public Fornecedor getFornecedorId(Integer codfornecedor) {
        return fornecedorService.buscarFornecedorPorId(codfornecedor);
    }

    @PostMapping("")
    public Fornecedor salvarFornecedor(@Valid @RequestBody NewFornecedorForm fornecedorForm) {
        return fornecedorService.salvarFornecedor(fornecedorForm);
    }

    @PutMapping("")
    public Fornecedor atualizarFornecedor(@Valid @RequestBody FornecedorForm fornecedorForm) {
        return fornecedorService.atualizarFornecedor(fornecedorForm);
    }

    @DeleteMapping("/{id}")
    public void excluirFornecedor(@PathVariable("id") Integer codfornecedor) {
        fornecedorService.excluirFornecedor(codfornecedor);
    }
}
