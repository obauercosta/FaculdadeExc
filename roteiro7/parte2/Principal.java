package roteiro7.parte2;

import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Aluno> listaAlunos = new ArrayList<>();

        System.out.print("Quantos alunos deseja cadastrar? ");
        int total = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < total; i++) {
            System.out.println("Aluno " + (i + 1));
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
            listaAlunos.add(aluno);
        }

        System.out.println("\nListando os Alunos:");
        System.out.println("-----------------------------");
        for (Aluno aluno : listaAlunos) {
            System.out.println("Matricula : " + aluno.getMatricula());
            System.out.println("Nome : " + aluno.getNome());
            System.out.println("Curso : " + aluno.getCurso());
            System.out.println("Ano Ingresso : " + aluno.getAnoIngresso());
            System.out.println("---------------------------------");
        }

        sc.close();
    }
}
