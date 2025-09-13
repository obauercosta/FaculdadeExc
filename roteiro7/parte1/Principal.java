package roteiro7.parte1;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno[] listaAlunos = new Aluno[3];

        for (int i = 0; i < listaAlunos.length; i++) {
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

            listaAlunos[i] = new Aluno(mat, nome, curso, ano);
        }

        System.out.println("\nListando os Alunos:");
        System.out.println("----------------------------------");
        for (int i = 0; i < listaAlunos.length; i++) {
            System.out.println("Matricula : " + listaAlunos[i].getMatricula());
            System.out.println("Nome : " + listaAlunos[i].getNome());
            System.out.println("Curso : " + listaAlunos[i].getCurso());
            System.out.println("Ano Ingresso : " + listaAlunos[i].getAnoIngresso());
            System.out.println("---------------------------------");
        }

        sc.close();

        // Pergunta 4 — Resposta no terminal
        System.out.println("\n[ANÁLISE] Limitações de vetor estático:");
        System.out.println("- Tamanho fixo: não é possível adicionar mais alunos sem alterar o código.");
        System.out.println("- Desperdício de memória se o vetor for maior que a quantidade real de alunos.");
        System.out.println("- Não é possível remover elementos dinamicamente.");
    }
}
