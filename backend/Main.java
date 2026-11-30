package LD_Candies.backend;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {
    public static void main(String[] args) {

        BigDecimal custoLeiteCondensado = new BigDecimal("4.75");
        BigDecimal custoCremeDeLeite = new BigDecimal ("2.50");
        BigDecimal custoMaracuja = new BigDecimal ("7.00");
        BigDecimal custoEmbalagem = new BigDecimal ("3.5");
        int unidadesProduzidas = 7;
        BigDecimal valorDistribuicao = new BigDecimal("1.00");
        BigDecimal custoDistribuicao = valorDistribuicao.multiply(new BigDecimal(unidadesProduzidas));

        BigDecimal custoTotal = custoLeiteCondensado
                .add(custoCremeDeLeite)
                .add(custoEmbalagem)
                .add(custoMaracuja)
                .add(custoDistribuicao);

         BigDecimal custoUnidade = custoTotal.divide(new BigDecimal(unidadesProduzidas), 2, RoundingMode.HALF_UP);

        System.out.println("O custo total somando todas as despesas é de: " + custoTotal + ", e o custo por cada unidade é de: " + custoUnidade);
        System.out.println(new BigDecimal("0.1").add(new BigDecimal("0.2")));

    }
}
