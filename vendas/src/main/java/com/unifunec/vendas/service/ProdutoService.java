package com.unifunec.vendas.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.forms.NewProdutoForm;
import com.unifunec.vendas.forms.ProdutoFilterForm;
import com.unifunec.vendas.forms.ProdutoForm;
import com.unifunec.vendas.models.Produto;
import com.unifunec.vendas.repository.FornecedorRepository;
import com.unifunec.vendas.repository.MarcaRepository;
import com.unifunec.vendas.repository.ProdutoRepository;
import com.unifunec.vendas.repository.TipoRepository;

import jakarta.persistence.criteria.Predicate;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private TipoRepository tipoRepository;

    @Autowired
    private MarcaRepository marcaRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto getProdutoById(Long id) {
        return produtoRepository.findById(id).orElseThrow(() -> new NotFoundException(
                "Produto não encontrado com o ID: " + id));
    }

    public Produto salvarProduto(NewProdutoForm produtoForm) {
        Produto produto = new Produto();
        produto.setNomeproduto(produtoForm.nomeproduto());
        produto.setQuantidade(produtoForm.quantidade());
        produto.setValor(produtoForm.valor());

        produto.setTipo(tipoRepository.findById(produtoForm.codtipo()).orElseThrow(() -> new NotFoundException(
                "Tipo não encontrado com o ID: " + produtoForm.codtipo())));

        produto.setMarca(
                marcaRepository.findById(produtoForm.codmarca()).orElseThrow(() -> new NotFoundException(
                        "Marca não encontrada com o ID: " + produtoForm.codmarca())));

        produto.setFornecedor(fornecedorRepository.findById(produtoForm.codfornecedor())
                .orElseThrow(() -> new NotFoundException(
                        "Fornecedor não encontrado com o ID: " + produtoForm.codfornecedor())));

        return produtoRepository.save(produto);
    }

    public Produto atualizarProduto(ProdutoForm produtoForm) {
        Produto produto = getProdutoById(produtoForm.codproduto());
        produto.setNomeproduto(produtoForm.nomeproduto());
        produto.setQuantidade(produtoForm.quantidade());
        produto.setValor(produtoForm.valor());

        produto.setTipo(tipoRepository.findById(produtoForm.codtipo()).orElseThrow(() -> new NotFoundException(
                "Tipo não encontrado com o ID: " + produtoForm.codtipo())));

        produto.setMarca(
                marcaRepository.findById(produtoForm.codmarca()).orElseThrow(() -> new NotFoundException(
                        "Marca não encontrada com o ID: " + produtoForm.codmarca())));

        produto.setFornecedor(fornecedorRepository.findById(produtoForm.codfornecedor())
                .orElseThrow(() -> new NotFoundException(
                        "Fornecedor não encontrado com o ID: " + produtoForm.codfornecedor())));

        return produtoRepository.save(produto);
    }

    public Produto buscarProdutoPorId(Long id) {
        return produtoRepository.findById(id).orElseThrow(() -> new NotFoundException(
                "Produto não encontrado com o ID: " + id));
    }

    public List<Produto> listarProdutos(ProdutoFilterForm filterForm) {
        return produtoRepository.findAll((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filterForm.nomeproduto() != null) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("nomeproduto")),
                        "%" + filterForm.nomeproduto().toLowerCase() + "%"));
            }

            if (filterForm.codtipo() != null) {
                predicates.add(criteriaBuilder.equal(root.get("tipo").get("codtipo"), filterForm.codtipo()));
            }

            if (filterForm.codmarca() != null) {
                predicates.add(criteriaBuilder.equal(root.get("marca").get("codmarca"), filterForm.codmarca()));
            }

            if (filterForm.codfornecedor() != null) {
                predicates.add(
                        criteriaBuilder.equal(root.get("fornecedor").get("codfornecedor"), filterForm.codfornecedor()));
            }

            if (filterForm.valorMin() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("valor"), filterForm.valorMin()));
            }

            if (filterForm.valorMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("valor"), filterForm.valorMax()));
            }

            if (filterForm.quantidadeMin() != null) {
                predicates
                        .add(criteriaBuilder.greaterThanOrEqualTo(root.get("quantidade"), filterForm.quantidadeMin()));
            }

            if (filterForm.quantidadeMax() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("quantidade"), filterForm.quantidadeMax()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }

    public void excluirProduto(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado com o ID: " + id));

        produtoRepository.delete(produto);
    }
}
