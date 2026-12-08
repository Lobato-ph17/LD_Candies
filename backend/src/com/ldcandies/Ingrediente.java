package com.ldcandies;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Ingrediente {
    private String nome; 
    private BigDecimal precoEmbalagem;
    private BigDecimal quantidadeEmbalagem;
    private String unidade;

    public Ingrediente(String nome, BigDecimal precoEmbalagem, BigDecimal quantidadeEmbalagem, String unidade) {
        this.nome = nome;
        this.precoEmbalagem = precoEmbalagem;
        this.quantidadeEmbalagem = quantidadeEmbalagem;
        this.unidade = unidade;
    }

    public BigDecimal custoDe(BigDecimal quantidadeUsada) {
        return precoEmbalagem
               .multiply(quantidadeUsada)
               .divide(quantidadeEmbalagem, 4 , RoundingMode.HALF_UP);
    }

    public BigDecimal custoPor100(){
        return custoDe(new BigDecimal("100"));
    }

    public String getNome(){
        return nome;
    }

    public String getUnidade(){
        return unidade;
    }
}

