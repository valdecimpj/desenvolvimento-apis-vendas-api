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

import com.unifunec.vendas.forms.MarcaForm;
import com.unifunec.vendas.forms.NewMarcaForm;
import com.unifunec.vendas.models.Marca;
import com.unifunec.vendas.service.MarcaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/marcas")
public class MarcaController {
    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping("")
    public List<Marca> listarMarcas() {
        return marcaService.getAllMarcas();
    }

    @GetMapping("/by-nome/{nome}")
    public List<Marca> listarMarcasPorNome(@PathVariable String nome) {
        return marcaService.getMarcasByNome(nome);
    }

    @GetMapping("/{id}")
    public Marca getMarcaId(@PathVariable Integer id) {
        return marcaService.getMarcaId(id);
    }

    @PostMapping("")
    public Marca criarMarca(@Valid @RequestBody NewMarcaForm form) {
        return marcaService.salvarMarca(form.nome());
    }

    @PutMapping("")
    public Marca atualizarMarca(@Valid @RequestBody MarcaForm form) {
        return marcaService.atualizarMarca(form.id(), form.nome());
    }

    @DeleteMapping("/{id}")
    public void excluirMarca(@PathVariable("id") Integer id) {
        marcaService.excluirMarca(id);
    }
}
