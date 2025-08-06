package br.com.orientacaoAObjetos.Desafio1;

public class ContaBancariaPrincipal {
    public static void main(String[] args) {
    ContaBancaria contaBanco = new ContaBancaria();
    contaBanco.setSaldo(200);
    contaBanco.setNumeroConta(6);
    contaBanco.titular = "Arthur";

    contaBanco.exibir();

    }
}
