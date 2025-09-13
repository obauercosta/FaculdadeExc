package roteiro7.parte3;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Aluno> listaAlunos = new ArrayList<>();

        System.out.print("Quantos alunos deseja cadastrar? ");
        int total = sc.nextInt();
        sc.nextLine(); // limpar buffer

        for (int i = 0; i < total; i++) {
            System.out.println("\nAluno " + (i + 1));
            System.out.print("Matrícula: ");
            int mat = sc.nextInt();
            sc.nextLine();
            System.out.print("Nome: ");
            String nome = sc.nextLine();
            System.out.print("Curso: ");
            String curso = sc.nextLine();
            System.out.print("Ano de Ingresso: ");
            int ano = sc.nextInt();
            sc.nextLine();

            Aluno aluno = new Aluno(mat, nome, curso, ano);

            System.out.print("Quantas disciplinas deseja adicionar? ");
            int qtdDisc = sc.nextInt();
            sc.nextLine();

            for (int j = 0; j < qtdDisc; j++) {
                System.out.print("Disciplina " + (j + 1) + ": ");
                String disc = sc.nextLine();
                aluno.adicionarDisciplina(disc);
            }

            listaAlunos.add(aluno);
        }

        // Exibindo dados
        System.out.println("\nResumo dos alunos:");
        for (Aluno a : listaAlunos) {
            System.out.println("-----------------------------------------");
            System.out.println("Matricula : " + a.getMatricula());
            System.out.println("Nome : " + a.getNome());
            System.out.println("Curso : " + a.getCurso());
            System.out.println("Ano Ingresso : " + a.getAnoIngresso());
            System.out.println("Disciplinas Matriculadas (" + a.getListaDisciplinas().size() + "):");
            for (String d : a.getListaDisciplinas()) {
                System.out.println(" - " + d);
            }
        }

        sc.close();
    }
}
