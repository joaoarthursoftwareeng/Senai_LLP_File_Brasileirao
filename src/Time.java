public class Time {
    private String nome;
    private int pontos;
    private int golsFeitos;
    private int golsSofridos;

    public Time(String nome) {
        this.nome = nome;
        this.pontos = 0;
        this.golsFeitos = 0;
        this.golsSofridos = 0;
    }

    public void registrarResultado(int golsMarcados, int golsTomados) {
        this.golsFeitos += golsMarcados;
        this.golsSofridos += golsTomados;

        if (golsMarcados > golsTomados) {
            this.pontos += 3;
        } else if (golsMarcados == golsTomados) {
            this.pontos += 1;
        }
    }

    public String getNome() {
        return nome;
    }

    public int getPontos() {
        return pontos;
    }

    public int getSaldo() {
        return golsFeitos - golsSofridos;
    }

    public int getGolsFeitos() {
        return golsFeitos;
    }

    public int getGolsSofridos() {
        return golsSofridos;
    }
}
