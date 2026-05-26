package com.unifunec.vendas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.models.Bairro;
import com.unifunec.vendas.repository.BairroRepository;

@Service
public class BairroService {
    @Autowired
    private BairroRepository bairroRepository;

    public BairroService(BairroRepository bairroRepository) {
        this.bairroRepository = bairroRepository;
    }

    public Bairro getBairroById(Integer id) {
        return bairroRepository.findById(id).orElseThrow(() -> new NotFoundException(
                "Bairro não encontrado com o ID: " + id));
    }

    public Bairro salvarBairro(String nome) {
        Bairro bairro = null;
        bairro = bairroRepository.findByNomebairro(nome);
        
        if (bairro == null) {
            bairro = new Bairro();
            bairro.setNomebairro(nome);
            return bairroRepository.save(bairro);
        }

        return bairro;
    }

    public void excluirBairro(Integer codbairro) {
        Bairro bairro = bairroRepository.findById(codbairro)
                .orElseThrow(() -> new NotFoundException(
                        "Bairro não encontrado com o ID: " + codbairro));

        bairroRepository.delete(bairro);
    }
}
