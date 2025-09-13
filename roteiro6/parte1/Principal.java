package roteiro6.parte1;

public class Principal {
    public static void main(String[] args) {
        // 4) criar objeto Ligacao e exibir dados
        Ligacao lig = new Ligacao(
                "121212", "565656", "Aeroporto", "Centro", "10:00:00");

        System.out.println("Origem: " + lig.getNumOrigem());
        System.out.println("Destino: " + lig.getNumDestino());
        System.out.println("Local Origem: " + lig.getLocalOrigem());
        System.out.println("Local Destino:" + lig.getLocalDestino());
        System.out.println("Início: " + lig.getHoraInicio());
        System.out.println("Término: " + lig.getHoraFim());
    }
}
