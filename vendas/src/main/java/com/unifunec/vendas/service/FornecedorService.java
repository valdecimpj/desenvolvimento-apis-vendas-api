package com.unifunec.vendas.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.forms.FornecedorFilterForm;
import com.unifunec.vendas.forms.FornecedorForm;
import com.unifunec.vendas.forms.NewFornecedorForm;
import com.unifunec.vendas.models.Fornecedor;
import com.unifunec.vendas.repository.BairroRepository;
import com.unifunec.vendas.repository.CepRepository;
import com.unifunec.vendas.repository.CidadeRepository;
import com.unifunec.vendas.repository.FornecedorRepository;
import com.unifunec.vendas.repository.RuaRepository;

import jakarta.persistence.criteria.Predicate;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Autowired
    private RuaRepository ruaRepository;

    @Autowired
    private BairroRepository bairroRepository;

    @Autowired
    private CepRepository cepRepository;

    @Autowired
    private CidadeRepository cidadeRepository;

    public FornecedorService(FornecedorRepository fornecedorRepository, RuaRepository ruaRepository,
            BairroRepository bairroRepository, CepRepository cepRepository,
            CidadeRepository cidadeRepository) {
        this.fornecedorRepository = fornecedorRepository;
        this.ruaRepository = ruaRepository;
        this.bairroRepository = bairroRepository;
        this.cepRepository = cepRepository;
        this.cidadeRepository = cidadeRepository;
    }

    public Fornecedor salvarFornecedor(NewFornecedorForm fornecedorForm) {
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setNomefornecedor(fornecedorForm.nomefornecedor());
        fornecedor.setEmailfornecedor(fornecedorForm.emailfornecedor());
        fornecedor.setTelefonefornecedor(fornecedorForm.telefonefornecedor());

        fornecedor.setRua(ruaRepository.findById(fornecedorForm.codrua())
                .orElseThrow(() -> new NotFoundException(
                        "Rua não encontrada com o ID: " + fornecedorForm.codrua())));

        fornecedor.setBairro(bairroRepository.findById(fornecedorForm.codbairro())
                .orElseThrow(() -> new NotFoundException(
                        "Bairro não encontrado com o ID: " + fornecedorForm.codbairro())));

        fornecedor.setCep(cepRepository.findById(fornecedorForm.codcep())
                .orElseThrow(() -> new NotFoundException(
                        "CEP não encontrado com o ID: " + fornecedorForm.codcep())));

        fornecedor.setCidade(cidadeRepository.findById(fornecedorForm.codcidade())
                .orElseThrow(() -> new NotFoundException(
                        "Cidade não encontrada com o ID: " + fornecedorForm.codcidade())));

        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor atualizarFornecedor(FornecedorForm fornecedorForm) {
        Fornecedor fornecedor = fornecedorRepository.findById(fornecedorForm.codfornecedor())
                .orElseThrow(() -> new NotFoundException(
                        "Fornecedor não encontrado com o ID: "
                                + fornecedorForm.codfornecedor()));

        fornecedor.setNomefornecedor(fornecedorForm.nomefornecedor());
        fornecedor.setEmailfornecedor(fornecedorForm.emailfornecedor());
        fornecedor.setTelefonefornecedor(fornecedorForm.telefonefornecedor());

        fornecedor.setRua(ruaRepository.findById(fornecedorForm.codrua())
                .orElseThrow(() -> new NotFoundException(
                        "Rua não encontrada com o ID: " + fornecedorForm.codrua())));

        fornecedor.setBairro(bairroRepository.findById(fornecedorForm.codbairro())
                .orElseThrow(() -> new NotFoundException(
                        "Bairro não encontrado com o ID: " + fornecedorForm.codbairro())));

        fornecedor.setCep(cepRepository.findById(fornecedorForm.codcep())
                .orElseThrow(() -> new NotFoundException(
                        "CEP não encontrado com o ID: " + fornecedorForm.codcep())));

        fornecedor.setCidade(cidadeRepository.findById(fornecedorForm.codcidade())
                .orElseThrow(() -> new NotFoundException(
                        "Cidade não encontrada com o ID: " + fornecedorForm.codcidade())));

        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor buscarFornecedorPorId(Integer codfornecedor) {
        return fornecedorRepository.findById(codfornecedor)
                .orElseThrow(() -> new NotFoundException(
                        "Fornecedor não encontrado com o ID: " + codfornecedor));
    }

    public List<Fornecedor> listarFornecedores(FornecedorFilterForm filterForm) {
        return fornecedorRepository.findAll((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filterForm.nomefornecedor() != null)
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("nomefornecedor")),
                        "%" + filterForm.nomefornecedor().toLowerCase() + "%"));

            if (filterForm.codrua() != null)
                predicates.add(criteriaBuilder.equal(root.get("rua").get("codrua"),
                        filterForm.codrua()));

            if (filterForm.codbairro() != null)
                predicates.add(criteriaBuilder.equal(root.get("bairro").get("codbairro"),
                        filterForm.codbairro()));

            if (filterForm.codcep() != null)
                predicates.add(criteriaBuilder.equal(root.get("cep").get("codcep"),
                        filterForm.codcep()));

            if (filterForm.codcidade() != null)
                predicates.add(criteriaBuilder.equal(root.get("cidade").get("codcidade"),
                        filterForm.codcidade()));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }

    public void excluirFornecedor(Integer codfornecedor) {
        Fornecedor fornecedor = fornecedorRepository.findById(codfornecedor)
                .orElseThrow(() -> new NotFoundException(
                        "Fornecedor não encontrado com o ID: " + codfornecedor));

        fornecedorRepository.delete(fornecedor);
    }
}
