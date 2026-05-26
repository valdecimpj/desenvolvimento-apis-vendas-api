package com.unifunec.vendas.service;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.forms.CompraFilterForm;
import com.unifunec.vendas.forms.CompraForm;
import com.unifunec.vendas.forms.NovaCompraForm;
import com.unifunec.vendas.models.Cliente;
import com.unifunec.vendas.models.Compra;
import com.unifunec.vendas.repository.ClienteRepository;
import com.unifunec.vendas.repository.CompraRepository;

import jakarta.persistence.criteria.Predicate;

@Service
public class CompraService {
    @Autowired
    private CompraRepository compraRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public CompraService(CompraRepository compraRepository, ClienteRepository clienteRepository) {
        this.compraRepository = compraRepository;
        this.clienteRepository = clienteRepository;
    }

    public Compra salvarCompra(NovaCompraForm novaCompraForm) {
        Compra compra = new Compra();
        compra.setDatacompra(novaCompraForm.data());

        Cliente cliente = clienteRepository.findById(novaCompraForm.codcliente())
                .orElseThrow(() -> new NotFoundException(
                        "Cliente não encontrado com o ID: " + novaCompraForm.codcliente()));

        compra.setCliente(cliente);
        return compraRepository.save(compra);
    }

    public Compra atualizarCompra(CompraForm compraForm) {
        Compra compra = compraRepository.findById(compraForm.codcompra())
                .orElseThrow(() -> new NotFoundException(
                        "Compra não encontrada com o ID: " + compraForm.codcompra()));

        compra.setDatacompra(compraForm.data());

        Cliente cliente = clienteRepository.findById(compraForm.codcliente())
                .orElseThrow(() -> new NotFoundException(
                        "Cliente não encontrado com o ID: " + compraForm.codcliente()));

        compra.setCliente(cliente);
        return compraRepository.save(compra);
    }

    public List<Compra> listarCompras(CompraFilterForm compraFilterForm) {
        return compraRepository.findAll(Specification.where((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (compraFilterForm.dataInicio() != null)
                predicates.add(
                        criteriaBuilder.greaterThanOrEqualTo(root.get("datacompra"),
                                Timestamp.from(compraFilterForm.dataInicio())));

            if (compraFilterForm.dataFim() != null)
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("datacompra"),
                        Timestamp.from(compraFilterForm.dataFim())));

            if (compraFilterForm.codcliente() != null)
                predicates.add(
                        criteriaBuilder.equal(root.get("cliente").get("codcliente"), compraFilterForm.codcliente()));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        }));
    }

    public Compra buscarCompraPorId(Long id) {
        return compraRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Compra não encontrada com o ID: " + id));
    }

    public void excluirCompra(Long id) {
        Compra compra = compraRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Compra não encontrada com o ID: " + id));
                
        compraRepository.delete(compra);
    }
}
