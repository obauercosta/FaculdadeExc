import java.util.Scanner;

public class Vetores01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Vetores de nomes e notas
        String[] nomes = new String[3];
        double[][] notas = new double[3][4];
        double[] medias = new double[3];
        String estado[] = new String[3];

        try {
            for (int i = 0; i < 3; i++) {
                System.out.println("Escreva o nome do aluno: ");
                nomes[i] = scanner.next();
                System.out.println("Notas: ");
                for (int j = 0; j < 4; j++) {
                    notas[i][j] = scanner.nextDouble();
                    medias[i] = medias[i] + notas[i][j];
                }
                medias[i] = medias[i] / 4;

                if (medias[i] >= 5 && medias[i] < 7) {
                    estado[i] = "Recuperação";
                } else if (medias[i] >= 7) {
                    estado[i] = "Aprovado";
                } else {
                    estado[i] = "Reprovado";
                }
            }
            
            for (int i = 0; i < 3; i++) {
                System.out.println("---------------------------");
                System.out.println(nomes[i]);
                System.out.println(medias[i]);
                System.out.println(estado[i]);
                System.out.println("---------------------------");
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        scanner.close();
    }
}
