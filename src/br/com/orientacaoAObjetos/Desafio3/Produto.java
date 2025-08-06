package br.com.orientacaoAObjetos.Desafio3;

public class Produto {
    private String nome;
    private int preco;



    public String getNome() {
        return nome;
    }



    public double getPreco() {
        return preco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public void setPreco(int preco) {
        this.preco = preco;
    }

    public void aplicarDesconto(double percentual) {
        double desconto = preco * (percentual / 100);
        preco -= desconto;
        System.out.println("O desconto é de: " + desconto + " e o valor ficou em: " + preco);
    }

}
