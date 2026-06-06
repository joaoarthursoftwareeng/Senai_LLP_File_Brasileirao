import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainCampeonato {
    public static void main(String[] args) {
        Map<String, Time> times = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("jogos.txt"))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;

                String[] partes = linha.split(",");
                if (partes.length != 4) continue;

                String nomeTimeA = partes[1].trim();
                String nomeTimeB = partes[2].trim();
                String resultado = partes[3].trim();

                String[] placar = resultado.split("x");
                if (placar.length != 2) continue;

                int golsA = Integer.parseInt(placar[0].trim());
                int golsB = Integer.parseInt(placar[1].trim());

                times.putIfAbsent(nomeTimeA, new Time(nomeTimeA));
                times.putIfAbsent(nomeTimeB, new Time(nomeTimeB));

                times.get(nomeTimeA).registrarResultado(golsA, golsB);
                times.get(nomeTimeB).registrarResultado(golsB, golsA);
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo jogos.txt: " + e.getMessage());
            return;
        }

        List<Time> classificacao = new ArrayList<>(times.values());
        classificacao.sort((a, b) -> {
            if (b.getPontos() != a.getPontos()) {
                return Integer.compare(b.getPontos(), a.getPontos());
            }
            return Integer.compare(b.getSaldo(), a.getSaldo());
        });

        int maxNome = 4;
        for (Time t : classificacao) {
            if (t.getNome().length() > maxNome) {
                maxNome = t.getNome().length();
            }
        }

        String separador = "+" + "-".repeat(4) + "+" + "-".repeat(maxNome + 2) + "+" + "-".repeat(9) + "+" + "-".repeat(8) + "+";
        String formato = "| %-2s | %-" + maxNome + "s | %-7s | %-6s |";

        System.out.println(separador);
        System.out.printf((formato) + "%n", "#", "Time", "Pontos", "Saldo");
        System.out.println(separador);

        for (int i = 0; i < classificacao.size(); i++) {
            Time t = classificacao.get(i);
            System.out.printf((formato) + "%n", (i + 1) + "º", t.getNome(), t.getPontos(), t.getSaldo());
        }

        System.out.println(separador);
    }
}
