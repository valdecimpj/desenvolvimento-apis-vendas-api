package com.unifunec.vendas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.models.Cep;
import com.unifunec.vendas.repository.CepRepository;

@Service
public class CepService {
    @Autowired
    private CepRepository cepRepository;

    public CepService(CepRepository cepRepository) {
        this.cepRepository = cepRepository;
    }

    public Cep getCepById(Integer id) {
        return cepRepository.findById(id).orElseThrow(() -> new NotFoundException(
                "CEP não encontrado com o ID: " + id));
    }

    public Cep salvarCep(String numero) {
        Cep cep = null;
        String numeroLimpo = numero.replaceAll("[^\\d]", "");

        if (numeroLimpo.length() != 8) {
            throw new IllegalArgumentException("Número de CEP inválido: " + numero);
        }

        cep = cepRepository.findByNumerocep(numeroLimpo);
        
        if (cep == null) {
            cep = new Cep();
            cep.setNumerocep(numero);
            return cepRepository.save(cep);
        }

        return cep;
    }

    public Cep getByNumeroCep(String numero) {
        return cepRepository.findByNumerocep(numero);
    }

    public void excluirCep(Integer codcep) {
        Cep cep = cepRepository.findById(codcep)
                .orElseThrow(() -> new NotFoundException(
                        "CEP não encontrado com o ID: " + codcep));

        cepRepository.delete(cep);
    }
}
