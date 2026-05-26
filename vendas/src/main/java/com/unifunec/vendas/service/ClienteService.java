package com.unifunec.vendas.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.forms.ClienteFilterForm;
import com.unifunec.vendas.forms.ClienteForm;
import com.unifunec.vendas.forms.NewClienteForm;
import com.unifunec.vendas.models.Cliente;
import com.unifunec.vendas.repository.BairroRepository;
import com.unifunec.vendas.repository.CepRepository;
import com.unifunec.vendas.repository.CidadeRepository;
import com.unifunec.vendas.repository.ClienteRepository;
import com.unifunec.vendas.repository.RuaRepository;
import com.unifunec.vendas.repository.SexoRepository;

import jakarta.persistence.criteria.Predicate;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private SexoRepository sexoRepository;

    @Autowired
    private RuaRepository ruaRepository;

    @Autowired
    private BairroRepository bairroRepository;

    @Autowired
    private CepRepository cepRepository;

    @Autowired
    private CidadeRepository cidadeRepository;

    public ClienteService(ClienteRepository clienteRepository, SexoRepository sexoRepository,
            RuaRepository ruaRepository, BairroRepository bairroRepository, CepRepository cepRepository,
            CidadeRepository cidadeRepository) {
        this.clienteRepository = clienteRepository;
        this.sexoRepository = sexoRepository;
        this.ruaRepository = ruaRepository;
        this.bairroRepository = bairroRepository;
        this.cepRepository = cepRepository;
        this.cidadeRepository = cidadeRepository;
    }

    public Cliente salvarCliente(NewClienteForm clienteForm) {
        Cliente cliente = new Cliente();
        cliente.setNomecliente(clienteForm.nomecliente());

        cliente.setSexo(sexoRepository.findById(clienteForm.codsexo())
                .orElseThrow(() -> new NotFoundException(
                        "Sexo não encontrado com o ID: " + clienteForm.codsexo())));

        cliente.setRua(ruaRepository.findById(clienteForm.codrua())
                .orElseThrow(() -> new NotFoundException(
                        "Rua não encontrada com o ID: " + clienteForm.codrua())));

        cliente.setBairro(bairroRepository.findById(clienteForm.codbairro())
                .orElseThrow(() -> new NotFoundException(
                        "Bairro não encontrado com o ID: " + clienteForm.codbairro())));

        cliente.setCep(cepRepository.findById(clienteForm.codcep())
                .orElseThrow(() -> new NotFoundException(
                        "Cep não encontrado com o ID: " + clienteForm.codcep())));

        cliente.setCidade(cidadeRepository.findById(clienteForm.codcidade())
                .orElseThrow(() -> new NotFoundException(
                        "Cidade não encontrada com o ID: " + clienteForm.codcidade())));

        return clienteRepository.save(cliente);
    }

    public Cliente atualizarCliente(ClienteForm clienteForm) {
        Cliente cliente = clienteRepository.findById(clienteForm.codcliente())
                .orElseThrow(() -> new NotFoundException(
                        "Cliente não encontrado com o ID: " + clienteForm.codcliente()));

        cliente.setNomecliente(clienteForm.nomecliente());

        cliente.setSexo(sexoRepository.findById(clienteForm
                .codsexo()).orElseThrow(
                        () -> new NotFoundException(
                                "Sexo não encontrado com o ID: "
                                        + clienteForm.codsexo())));

        cliente.setRua(ruaRepository.findById(clienteForm
                .codrua()).orElseThrow(
                        () -> new NotFoundException(
                                "Rua não encontrada com o ID: "
                                        + clienteForm.codrua())));

        cliente.setBairro(bairroRepository.findById(clienteForm
                .codbairro()).orElseThrow(
                        () -> new NotFoundException(
                                "Bairro não encontrado com o ID: "
                                        + clienteForm.codbairro())));

        cliente.setCep(cepRepository.findById(clienteForm
                .codcep()).orElseThrow(
                        () -> new NotFoundException(
                                "Cep não encontrado com o ID: "
                                        + clienteForm.codcep())));

        cliente.setCidade(cidadeRepository.findById(clienteForm
                .codcidade()).orElseThrow(
                        () -> new NotFoundException(
                                "Cidade não encontrada com o ID: "
                                        + clienteForm.codcidade())));

        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarClientes(ClienteFilterForm clienteFilterForm) {
        return clienteRepository.findAll((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (clienteFilterForm.nomecliente() != null)
                predicates.add(
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("nomecliente")), "%"
                                + clienteFilterForm.nomecliente().toLowerCase() + "%"));

            if (clienteFilterForm.codsexo() != null)
                predicates.add(
                        criteriaBuilder.equal(root.get("sexo").get("codsexo"),
                                clienteFilterForm.codsexo()));

            if (clienteFilterForm.codrua() != null)
                predicates.add(
                        criteriaBuilder.equal(root.get("rua").get("codrua"),
                                clienteFilterForm.codrua()));

            if (clienteFilterForm.codbairro() != null)
                predicates.add(
                        criteriaBuilder.equal(root.get("bairro").get("codbairro"),
                                clienteFilterForm.codbairro()));

            if (clienteFilterForm.codcep() != null)
                predicates.add(
                        criteriaBuilder.equal(root.get("cep").get("codcep"),
                                clienteFilterForm.codcep()));

            if (clienteFilterForm.codcidade() != null)
                predicates.add(
                        criteriaBuilder.equal(root.get("cidade").get("codcidade"),
                                clienteFilterForm.codcidade()));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }

    public Cliente buscarClientePorId(Integer codcliente) {
        return clienteRepository.findById(codcliente)
                .orElseThrow(() -> new NotFoundException(
                        "Cliente não encontrado com o ID: " + codcliente));
    }

    public void excluirCliente(Integer codcliente) {
        Cliente cliente = clienteRepository.findById(codcliente)
                .orElseThrow(() -> new NotFoundException(
                        "Cliente não encontrado com o ID: " + codcliente));

        clienteRepository.delete(cliente);
    }
}
