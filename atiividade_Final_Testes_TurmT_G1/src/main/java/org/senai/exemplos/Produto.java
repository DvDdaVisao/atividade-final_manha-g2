package org.senai.exemplos;

// Superclasse
public class Produto {
    public String nomeproduto;
    public float preco;
    public float percentual = 0.10f;


    public Produto(String nomeproduto, float preco) {
        this.nomeproduto = nomeproduto;
        this.preco = preco;
    }


    public float calcularDesconto() {
        float desconto = preco * percentual;
        return preco - desconto;
    }

    public void exibirInfo() {
        System.out.println("Produto: " + nomeproduto + " - Preço: " + preco);
    }
}