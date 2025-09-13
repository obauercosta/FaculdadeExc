package roteiro6.parte3;

public class Principal {
    public static void main(String[] args) {
        Tempo inicio = new Tempo(10, 0, 0);
        Ligacao lig = new Ligacao("121212", "565656", "Aeroporto", "Centro", inicio);

        // Cenário 1: 10:00:00 -> 10:00:01
        Tempo fim1 = new Tempo(10, 0, 1);
        lig.setHoraFim(fim1);
        System.out.println("\nTeste: 10:00:00 -> 10:00:01");
        System.out.println("  Duração exata (min): " + lig.getHoraFim().duracaoEmMinutos(inicio));
        System.out.println("  Valor exato: R$" + lig.calcularValor());
        System.out.println("  Valor minuto cheio: R$" + lig.calcularValorPorMinutoCheio());

        // Cenário 2: 10:00:00 -> 10:05:01
        Tempo fim2 = new Tempo(10, 5, 1);
        lig.setHoraFim(fim2);
        System.out.println("\nTeste: 10:00:00 -> 10:05:01");
        System.out.println("  Duração exata (min): " + lig.getHoraFim().duracaoEmMinutos(inicio));
        System.out.println("  Valor exato: R$" + lig.calcularValor());
        System.out.println("  Valor minuto cheio: R$" + lig.calcularValorPorMinutoCheio());

        // Cenário 3: 10:00:00 -> 10:05:35
        Tempo fim3 = new Tempo(10, 5, 35);
        lig.setHoraFim(fim3);
        System.out.println("\nTeste: 10:00:00 -> 10:05:35");
        System.out.println("  Duração exata (min): " + lig.getHoraFim().duracaoEmMinutos(inicio));
        System.out.println("  Valor exato: R$" + lig.calcularValor());
        System.out.println("  Valor minuto cheio: R$" + lig.calcularValorPorMinutoCheio());

        // Cenário 4: 09:55:50 -> 10:03:53
        Tempo inicio2 = new Tempo(9, 55, 50);
        Tempo fim4 = new Tempo(10, 3, 53);
        Ligacao lig2 = new Ligacao("121212", "565656", "Aeroporto", "Centro", inicio2);
        lig2.setHoraFim(fim4);
        System.out.println("\nTeste: 09:55:50 -> 10:03:53");
        System.out.println("  Duração exata (min): " + lig2.getHoraFim().duracaoEmMinutos(inicio2));
        System.out.println("  Valor exato: R$" + lig2.calcularValor());
        System.out.println("  Valor minuto cheio: R$" + lig2.calcularValorPorMinutoCheio());
    }
}
