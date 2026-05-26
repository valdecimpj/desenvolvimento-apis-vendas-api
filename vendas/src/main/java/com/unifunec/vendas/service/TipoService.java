package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.models.Tipo;
import com.unifunec.vendas.repository.TipoRepository;

@Service
public class TipoService {
    @Autowired
    private TipoRepository tipoRepository;

    public TipoService(TipoRepository tipoRepository) {
        this.tipoRepository = tipoRepository;
    }

    public Tipo getTipoId(Integer id) {
        return tipoRepository.findById(id).orElseThrow(() -> new NotFoundException(
                "Tipo não encontrado com o ID: " + id));
    }
    
    public List<Tipo> getTipoByNome(String nome) {
        return tipoRepository.findByNometipoContainingIgnoreCase(nome);
    }

    public Tipo salvarTipo(String nome) {
        Tipo tipo = new Tipo();
        tipo.setNometipo(nome);
        return tipoRepository.save(tipo);
    }

    public Tipo atualizarTipo(Integer codtipo, String nome) {
        Tipo tipo = tipoRepository.findById(codtipo)
                .orElseThrow(() -> new NotFoundException(
                        "Tipo não encontrado com o ID: " + codtipo));

        tipo.setNometipo(nome);
        return tipoRepository.save(tipo);
    }

    public List<Tipo> getAllTipos() {
        return tipoRepository.findAll();
    }

    public void excluirTipo(Integer codtipo) {
        Tipo tipo = tipoRepository.findById(codtipo)
                .orElseThrow(() -> new NotFoundException(
                        "Tipo não encontrado com o ID: " + codtipo));

        tipoRepository.delete(tipo);
    }
    
}
