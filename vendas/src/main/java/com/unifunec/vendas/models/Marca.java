package com.unifunec.vendas.models;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Marca {
   // marca = {codmarca, nomemarca} - FAZER 
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codmarca;

    @Column
    private String nomemarca;

    @OneToMany(mappedBy = "marca", cascade = CascadeType.DETACH)
    private List<Produto> produtos;


   
    public Integer getCodmarca() {
        return codmarca;
    }

    public void setCodmarca(Integer codmarca) {
        this.codmarca = codmarca;
    }

    public String getNomemarca() {
        return nomemarca;
    }

    public void setNomemarca(String nomemarca) {
        this.nomemarca = nomemarca;
    }

    public Marca(Integer codmarca, String nomemarca) {
        this.codmarca = codmarca;
        this.nomemarca = nomemarca;
    }

    public Marca() {
    }

    
}
