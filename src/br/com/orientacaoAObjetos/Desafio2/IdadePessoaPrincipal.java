package br.com.orientacaoAObjetos.Desafio2;

public class IdadePessoaPrincipal {
    public static void main(String[] args) {
        IdadePessoa idadePessoa = new IdadePessoa();
        idadePessoa.setNome("Arthur");
        idadePessoa.setIdade(18);

        idadePessoa.verificarIdade();
    }
}
