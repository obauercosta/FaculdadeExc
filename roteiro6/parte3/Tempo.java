package roteiro6.parte3;

public class Tempo {
    private int hora;
    private int minuto;
    private int segundo;

    public Tempo(int hora, int minuto, int segundo) {
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public int getSegundo() {
        return segundo;
    }

    public void setSegundo(int segundo) {
        this.segundo = segundo;
    }

    public int toSegundos() {
        return hora * 3600 + minuto * 60 + segundo;
    }

    public int duracaoEmSegundos(Tempo inicio) {
        return toSegundos() - inicio.toSegundos();
    }

    public int duracaoEmMinutos(Tempo inicio) {
        return duracaoEmSegundos(inicio) / 60;
    }

    public int duracaoEmMinutosArredondados(Tempo inicio) {
        int seg = duracaoEmSegundos(inicio);
        return (seg + 59) / 60;
    }
}
