public class Parser {

    public static String[] parsearPartida(String linha) {

        String[] partes = linha.split(":");

        if (partes.length != 4) {
            System.out.println("[ERRO] Linha inválida: " + linha);
            return null;
        }

        try {
            String time1 = partes[0].trim().toUpperCase();
            int gols1 = Integer.parseInt(partes[1].trim());
            String time2 = partes[2].trim().toUpperCase();
            int gols2 = Integer.parseInt(partes[3].trim());

            return new String[]{time1, String.valueOf(gols1), time2, String.valueOf(gols2)};

        } catch (Exception e) {
            System.out.println("[ERRO] Linha inválida: " + linha);
            return null;
        }
    }
}
