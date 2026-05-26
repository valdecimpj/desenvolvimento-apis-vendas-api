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

import com.unifunec.vendas.forms.ClienteFilterForm;
import com.unifunec.vendas.forms.ClienteForm;
import com.unifunec.vendas.forms.NewClienteForm;
import com.unifunec.vendas.models.Cliente;
import com.unifunec.vendas.service.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("")
    public List<Cliente> listarClientes(ClienteFilterForm filterForm) {
        return clienteService.listarClientes(filterForm);
    }

    @GetMapping("/{id}")
    public Cliente getClienteId(Integer codcliente) {
        return clienteService.buscarClientePorId(codcliente);
    }

    @PostMapping("")
    public Cliente salvarCliente(@Valid @RequestBody NewClienteForm clienteForm) {
        return clienteService.salvarCliente(clienteForm);
    }

    @PutMapping("")
    public Cliente atualizarCliente(@Valid @RequestBody ClienteForm clienteForm) {
        return clienteService.atualizarCliente(clienteForm);
    }

    @DeleteMapping("/{id}")
    public void excluirCliente(@PathVariable("id") Integer codcliente) {
        clienteService.excluirCliente(codcliente);
    }
}
