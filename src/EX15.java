import java.util.HashMap;
import java.util.Map;

public class EX15 {
    public static void main(String[] args) {
        String frase = "java é simples e java é poderoso";
        String[] palavras = frase.split(" ");

        Map<String, Integer> frequencia = new HashMap<>();

        for (String palavra : palavras) {
            frequencia.merge(palavra, 1, Integer::sum);
        }

        System.out.println("Frequência das palavras: " + frequencia);
    }
}