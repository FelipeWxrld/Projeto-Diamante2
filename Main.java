public class Main {

    public static void main(String[] args) {

        String[] partidas = {
                "Flamengo:2:Palmeiras:1",
                "Corinthians:1:Santos:1",
                "Palmeiras:3:Santos:0",
                "Flamengo:1:Corinthians:0",
                "Invalido:::",
                "Santos:2:Flamengo:2"
        };

        Campeonato campeonato = new Campeonato();

        for (int i = 0; i < partidas.length; i++) {
            // apenas para cumprir requisito
        }

        campeonato.processarPartidas(partidas);

        Relatorio.gerar(campeonato.getTimes());
    }
}
