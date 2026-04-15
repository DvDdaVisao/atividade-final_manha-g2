package org.senai.exemplos;

// Superclasse
public class Produto extends Main {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        super();
    }


    public double calcularDesconto(double percentual) {

        double desconto = preco * percentual;
        return preco - desconto;
    }

    public void exibirInfo() {
        System.out.println("Produto: " + nome + " - Preço: " + preco);
    }
}
