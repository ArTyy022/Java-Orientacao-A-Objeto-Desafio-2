package br.com.orientacaoAObjetos.Desafio3;

public class ProdutoPrincipal {
    public static void main(String[] args) {
        Produto produto= new Produto();
        produto.setNome("Mesa");
        produto.setPreco(300);


      produto.aplicarDesconto(10);
    }

}