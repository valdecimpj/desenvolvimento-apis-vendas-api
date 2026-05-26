package com.unifunec.vendas.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unifunec.vendas.models.Bairro;
import com.unifunec.vendas.service.BairroService;

@RestController
@RequestMapping("/bairros")
public class BairroController {
    private final BairroService bairroService;

    public BairroController(BairroService bairroService) {
        this.bairroService = bairroService;
    }

    @GetMapping("{id}")
    public Bairro getBairroById(@PathVariable Integer id) {
        return bairroService.getBairroById(id);
    }

    @PostMapping("{nome}")
    public Bairro salvarBairro(@PathVariable String nome) {
        return bairroService.salvarBairro(nome);
    }

    @DeleteMapping("/{id}")
    public void excluirBairro(@PathVariable("id") Integer id) {
        bairroService.excluirBairro(id);
    }
}
