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

import com.unifunec.vendas.forms.TipoForm;
import com.unifunec.vendas.models.Tipo;
import com.unifunec.vendas.service.TipoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tipos")
public class TipoController {
    private final TipoService tipoService;

    public TipoController(TipoService tipoService) {
        this.tipoService = tipoService;
    }

    @GetMapping("")
    public List<Tipo> listarTipos() {
        return tipoService.getAllTipos();
    }

    @GetMapping("/by-nome/{nome}")
    public List<Tipo> listarTiposPorNome(@PathVariable String nome) {
        return tipoService.getTipoByNome(nome);
    }

    @GetMapping("/{id}")
    public Tipo getTipoId(@PathVariable Integer id) {
        return tipoService.getTipoId(id);
    }

    @PostMapping("{nome}")
    public Tipo criarTipo(@PathVariable String nome) {
        return tipoService.salvarTipo(nome);
    }

    @PutMapping("")
    public Tipo atualizarTipo(@Valid @RequestBody TipoForm tipoForm) {
        return tipoService.atualizarTipo(tipoForm.id(), tipoForm.nome());
    }

    @DeleteMapping("/{id}")
    public void excluirTipo(@PathVariable("id") Integer id) {
        tipoService.excluirTipo(id);
    }
}
