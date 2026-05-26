package com.unifunec.vendas.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unifunec.vendas.models.Cep;
import com.unifunec.vendas.service.CepService;

@RestController
@RequestMapping("/ceps")
public class CepController {
    private final CepService cepService;

    public CepController(CepService cepService) {
        this.cepService = cepService;
    }

    @GetMapping("/by-numero/{cep}")
    public Cep getCepByNumero(@PathVariable String cep) {
        return cepService.getByNumeroCep(cep);
    }

    @GetMapping("/by-id/{id}")
    public Cep getCepById(@PathVariable Integer id) {
        return cepService.getCepById(id);
    }

    @PostMapping("{numero}")
    public Cep salvarCep(@PathVariable String numero) {
        return cepService.salvarCep(numero);
    }

    @DeleteMapping("/{id}")
    public void excluirCep(@PathVariable("id") Integer id) {
        cepService.excluirCep(id);
    }
}
