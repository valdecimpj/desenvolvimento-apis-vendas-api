package com.unifunec.vendas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.unifunec.vendas.models.Tipo;

@Repository
public interface TipoRepository extends JpaRepository<Tipo, Integer>, JpaSpecificationExecutor<Tipo> {
    List<Tipo> findByNometipoContainingIgnoreCase(String nome);

}
