package com.ldcandies;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Receita {
    private String nome;
    private int rendimento;
    private List<ItemReceita> itens = new ArrayList<>();

    public Receita(String nome, int rendimento){
        this.nome = nome;
        this.rendimento = rendimento; 
    }

    public void adicionarItem(ItemReceita item) {
        itens.add(item);
    }

    public BigDecimal custoTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for(ItemReceita item : itens){
            total = total.add(item.custo());
        }
        return total;
    }
}
