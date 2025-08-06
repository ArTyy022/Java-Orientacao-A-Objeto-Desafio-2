package br.com.orientacaoAObjetos.Desafio4;

public class Aluno {
    private String nome;
    private int notas;
    private int totalDeNotas;


    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNotas(int notas) {
        this.notas = notas;
    }

    public String getNome() {
        return nome;
    }

    public int getNotas() {
        return notas;
    }
    public void calcularMedia(double nota) {
        notas += nota;
        totalDeNotas++;

    } public double PegaMedia(){
        return notas / totalDeNotas;
    }
}
