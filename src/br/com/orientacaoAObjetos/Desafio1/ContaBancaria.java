package br.com.orientacaoAObjetos.Desafio1;

public class ContaBancaria {
    private int numeroConta;
    private int saldo;
    public String titular;

    public int getSaldo() {
        return saldo;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public void exibir(){
        System.out.println("O número da conta do titular " + titular + " é " + numeroConta + "\nE o seu saldo é: " + saldo);
    }
}
