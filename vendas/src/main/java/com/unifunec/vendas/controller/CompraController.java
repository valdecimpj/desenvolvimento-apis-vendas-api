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

import com.unifunec.vendas.forms.CompraFilterForm;
import com.unifunec.vendas.forms.CompraForm;
import com.unifunec.vendas.forms.NovaCompraForm;
import com.unifunec.vendas.models.Compra;
import com.unifunec.vendas.service.CompraService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/compras")
public class CompraController {
    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping("")
    public List<Compra> listarCompras(CompraFilterForm compraFilterForm) {
        return compraService.listarCompras(compraFilterForm);
    }

    @PostMapping("")
    public Compra salvarCompra(@Valid @RequestBody NovaCompraForm compraForm) {
        return compraService.salvarCompra(compraForm);
    }

    @PutMapping("")
    public Compra atualizarCompra(@Valid @RequestBody CompraForm compraForm) {
        return compraService.atualizarCompra(compraForm);
    }

    @GetMapping("/{id}")
    public Compra getCompraId(@PathVariable Long id) {
        return compraService.buscarCompraPorId(id);
    }

    @DeleteMapping("/{id}")
    public void excluirCompra(@PathVariable("id") Long id) {
        compraService.excluirCompra(id);
    }
}
