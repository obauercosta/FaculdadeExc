
package roteiro6.parte2;

public class Principal {
    public static void main(String[] args) {
        Tempo inicio = new Tempo(10, 0, 0);

        Ligacao lig = new Ligacao(
                "121212",
                "565656",
                "Aeroporto",
                "Centro",
                inicio);

        System.out.println("Origem: " + lig.getNumOrigem());
        System.out.println("Destino: " + lig.getNumDestino());
        System.out.println("Local Origem: " + lig.getLocalOrigem());
        System.out.println("Local Destino: " + lig.getLocalDestino());

        System.out.println("Início: " +
                lig.getHoraInicio().getHora() + ":" +
                lig.getHoraInicio().getMinuto() + ":" +
                lig.getHoraInicio().getSegundo());

        if (lig.getHoraFim() == null) {
            System.out.println("Término: não encerrada");
        } else {
            System.out.println("Término: " + lig.getHoraFim().getHora() + ":" + lig.getHoraFim().getMinuto() + ":"
                    + lig.getHoraFim().getSegundo());
        }
    }
}
