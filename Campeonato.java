import java.util.HashMap;
import java.util.Map;

public class Campeonato {

    Map<String, Time> times = new HashMap<>();

    public void processarPartidas(String[] partidas) {

        int i = 0;

        while (i < partidas.length) {

            String[] dados = Parser.parsearPartida(partidas[i]);

            if (dados != null) {

                String nome1 = dados[0];
                int gols1 = Integer.parseInt(dados[1]);
                String nome2 = dados[2];
                int gols2 = Integer.parseInt(dados[3]);

                Time t1 = times.computeIfAbsent(nome1, Time::new);
                Time t2 = times.computeIfAbsent(nome2, Time::new);

                t1.golsPro += gols1;
                t1.golsContra += gols2;

                t2.golsPro += gols2;
                t2.golsContra += gols1;

                if (gols1 > gols2) {
                    t1.pontos += 3;
                    t1.vitorias++;
                    t2.derrotas++;

                } else if (gols1 < gols2) {
                    t2.pontos += 3;
                    t2.vitorias++;
                    t1.derrotas++;

                } else {
                    t1.pontos += 1;
                    t2.pontos += 1;
                    t1.empates++;
                    t2.empates++;
                }
            }

            i++;
        }
    }

    public Map<String, Time> getTimes() {
        return times;
    }
}
