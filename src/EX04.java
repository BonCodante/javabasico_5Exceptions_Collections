import java.util.ArrayList;
import java.util.List;

public class EX04 {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Ana"); // Duplicado permitido em List

        System.out.println("Lista completa: " + nomes);
        System.out.println("Tamanho da List: " + nomes.size());
    }
}