package LD_Candies.backend;

public class Main {
    public static void main(String[] args) {
        double custoLeiteCondensado = 4.75;
        double custoCremeDeLeite = 2.50;
        double custoMaracuja = 7;
        double custoEmbalagem = 3.5;
        int unidadesProduzidas = 7;
        double valorDistribuicao = 1;
        double custoDistribuicao = valorDistribuicao * unidadesProduzidas;

        double custoTotal = custoLeiteCondensado + custoCremeDeLeite + custoEmbalagem + custoMaracuja + custoDistribuicao;
        double custoUnidade = custoTotal / unidadesProduzidas;

        System.out.println("O custo total somando todas as despesas é de: " + custoTotal + ", e o custo por cada unidade é de: " + custoUnidade);
        System.out.println(0.1 + 0.2);

    }
}
