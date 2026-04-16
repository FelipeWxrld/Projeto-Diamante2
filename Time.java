public class Time {
    String nome;
    int pontos;
    int vitorias;
    int empates;
    int derrotas;
    int golsPro;
    int golsContra;

    public Time(String nome) {
        this.nome = nome;
    }

    public int getSaldoGols() {
        return golsPro - golsContra;
    }

    public String getCategoria() {
        int pts = pontos;

        switch (pts) {
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                return "LÍDER";
            default:
                if (pts >= 14) return "G4";
                if (pts >= 8) return "MEIO DE TABELA";
                if (pts >= 4) return "ALERTA";
                return "REBAIXAMENTO";
        }
    }
}
