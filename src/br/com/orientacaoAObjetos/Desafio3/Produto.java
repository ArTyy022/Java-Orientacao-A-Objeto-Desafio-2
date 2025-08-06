package br.com.orientacaoAObjetos.Desafio3;

public class Produto {
    private String nome;
    private int preco;
    private double porcentagemDesconto;
    double  valorDesconto;

    public String getNome() {
        return nome;
    }

    public double getPorcentagemDesconto() {
        return porcentagemDesconto;
    }

    public double getPreco() {
        return preco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPorcentagemDesconto(double porcentagemDesconto) {
        this.porcentagemDesconto = porcentagemDesconto;
    }

    public void setPreco(int preco) {
        this.preco = preco;
    }
    public void aplicarDesconto(){
        double valorDesconto = preco - (preco - porcentagemDesconto / 100);
        System.out.println("O desconto do produto é " + valorDesconto);

    }

}
