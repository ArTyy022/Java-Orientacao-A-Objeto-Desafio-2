package br.com.orientacaoAObjetos.Desafio4;

public class AlunoPrincipal {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.setNome("Arthur");

        aluno.calcularMedia(6);
        aluno.calcularMedia(6);
        aluno.calcularMedia(6);
        System.out.println("Total das notas: " +aluno.getNotas());
        System.out.println("Média: " + aluno.PegaMedia());
    }
}
