package com.ldcandies;

import java.math.BigDecimal;

public class ItemReceita {
    private Ingrediente ingrediente;
    private BigDecimal quantidade;

    public ItemReceita(Ingrediente ingrediente, BigDecimal quantidade) {
        this.ingrediente = ingrediente;
        this.quantidade = quantidade;
    }

    public BigDecimal custo() {
        return ingrediente.custoDe(quantidade);
    }
}