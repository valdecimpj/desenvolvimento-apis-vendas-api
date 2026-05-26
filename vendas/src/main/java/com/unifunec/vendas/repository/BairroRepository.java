package com.unifunec.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.unifunec.vendas.models.Bairro;

@Repository
public interface BairroRepository extends JpaRepository<Bairro, Integer> {
    Bairro findByNomebairro(String nomebairro);

}
