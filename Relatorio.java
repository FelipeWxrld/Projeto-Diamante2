import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Relatorio {

    public static void gerar(Map<String, Time> mapa) {

        List<Time> lista = mapa.values().stream().collect(Collectors.toList());

        Time maiorAtaque = lista.stream()
                .max(Comparator.comparingInt(t -> t.golsPro))
                .orElse(null);

        System.out.println("Maior ataque: " + (maiorAtaque != null ? maiorAtaque.nome : "N/A"));

        double media = lista.stream()
                .mapToInt(t -> t.golsPro)
                .average()
                .orElse(0);

        System.out.println("Média de gols: " + media);

        List<Time> rebaixados = lista.stream()
                .filter(t -> t.pontos < 4)
                .collect(Collectors.toList());

        System.out.println("Rebaixamento:");
        rebaixados.forEach(t -> System.out.println(t.nome));

        List<Time> tabela = lista.stream()
                .sorted(Comparator.comparingInt((Time t) -> t.pontos).reversed())
                .collect(Collectors.toList());

        System.out.println("\n=== CAMPEONATO BRASILEIRO 2026 ===");
        System.out.println("POS | TIME        | PTS | V | E | D | SG | CATEGORIA");
        System.out.println("-----------------------------------------------------");

        int pos = 1;

        for (Time t : tabela) {
            System.out.println(String.format(
                    "%-3d | %-10s | %-3d | %-1d | %-1d | %-1d | %+3d | %s",
                    pos++,
                    t.nome,
                    t.pontos,
                    t.vitorias,
                    t.empates,
                    t.derrotas,
                    t.getSaldoGols(),
                    t.getCategoria()
            ));
        }
    }
}
