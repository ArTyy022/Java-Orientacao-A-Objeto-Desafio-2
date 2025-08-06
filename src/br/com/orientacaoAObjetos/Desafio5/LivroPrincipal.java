package br.com.orientacaoAObjetos.Desafio5;

public class LivroPrincipal {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.setAutor("trevor henderson");
        livro.setTitulo("long horse");

        livro.exibirDetalhes();
    }
}
