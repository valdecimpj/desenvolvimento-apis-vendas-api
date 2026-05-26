package com.unifunec.vendas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.unifunec.vendas.models.Marca;

@Repository
public interface MarcaRepository extends JpaRepository<Marca, Integer>, JpaSpecificationExecutor<Marca> {
        List<Marca> findByNomemarcaContainingIgnoreCase(String nomemarca);

}
