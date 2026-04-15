package org.senai.exemplos;

public class ProdutoEletronico extends Produto {
    private String garantiaMeses = "10";;

    public ProdutoEletronico(String nomeproduto, int preco) {
        super(nomeproduto, preco);
    }

    public void exibirGarantia() {
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
}
