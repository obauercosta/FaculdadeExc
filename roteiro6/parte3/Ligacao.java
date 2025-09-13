package roteiro6.parte3;

public class Ligacao {
    private String numOrigem;
    private String numDestino;
    private String localOrigem;
    private String localDestino;
    private Tempo horaInicio;
    private Tempo horaFim;

    // tarifa por minuto
    private static double tarifaPorMinuto = 1.0;

    public Ligacao(String numOrigem, String numDestino, String localOrigem, String localDestino, Tempo horaInicio) {
        this.numOrigem = numOrigem;
        this.numDestino = numDestino;
        this.localOrigem = localOrigem;
        this.localDestino = localDestino;
        this.horaInicio = horaInicio;
        this.horaFim = null;
    }

    // Getters e setters
    public String getNumOrigem() {
        return numOrigem;
    }

    public void setNumOrigem(String n) {
        this.numOrigem = n;
    }

    public String getNumDestino() {
        return numDestino;
    }

    public void setNumDestino(String d) {
        this.numDestino = d;
    }

    public String getLocalOrigem() {
        return localOrigem;
    }

    public void setLocalOrigem(String lo) {
        this.localOrigem = lo;
    }

    public String getLocalDestino() {
        return localDestino;
    }

    public void setLocalDestino(String ld) {
        this.localDestino = ld;
    }

    public Tempo getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Tempo hi) {
        this.horaInicio = hi;
    }

    public Tempo getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(Tempo hf) {
        this.horaFim = hf;
    }

    public boolean contemNumero(String numero) {
        return numero.equals(numOrigem) || numero.equals(numDestino);
    }

    public double calcularValor() {
        if (horaFim == null)
            return 0.0;
        int minutos = horaFim.duracaoEmMinutos(horaInicio);
        return minutos * tarifaPorMinuto;
    }

    public double calcularValorPorMinutoCheio() {
        if (horaFim == null)
            return 0.0;
        int minutos = horaFim.duracaoEmMinutosArredondados(horaInicio);
        return minutos * tarifaPorMinuto;
    }

    public static void setTarifaPorMinuto(double tarifa) {
        tarifaPorMinuto = tarifa;
    }

    public static double getTarifaPorMinuto() {
        return tarifaPorMinuto;
    }
}
