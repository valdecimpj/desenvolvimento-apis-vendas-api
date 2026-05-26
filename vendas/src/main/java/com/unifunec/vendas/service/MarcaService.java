package com.unifunec.vendas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.unifunec.vendas.exception.NotFoundException;
import com.unifunec.vendas.models.Marca;
import com.unifunec.vendas.repository.MarcaRepository;

@Service
public class MarcaService {
    @Autowired
    private MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public Marca salvarMarca(String nome) {
        Marca marca = new Marca();
        marca.setNomemarca(nome);
        return marcaRepository.save(marca);
    }

    public Marca atualizarMarca(Integer codmarca, String nome) {
        Marca marca = marcaRepository.findById(codmarca)
                .orElseThrow(() -> new NotFoundException(
                        "Marca não encontrada com o ID: " + codmarca));

        marca.setNomemarca(nome);
        return marcaRepository.save(marca);
    }

    public Marca getMarcaId(Integer id) {
        return marcaRepository.findById(id).orElseThrow(() -> new NotFoundException(
                "Marca não encontrada com o ID: " + id));
    }

    public List<Marca> getAllMarcas() {
        return marcaRepository.findAll();
    }

    public List<Marca> getMarcasByNome(String nome) {
        return marcaRepository.findByNomemarcaContainingIgnoreCase(nome);
    }

    public void excluirMarca(Integer codmarca) {
        Marca marca = marcaRepository.findById(codmarca)
                .orElseThrow(() -> new NotFoundException(
                        "Marca não encontrada com o ID: " + codmarca));

        marcaRepository.delete(marca);
    }
}
