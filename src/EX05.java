import java.util.HashSet;
import java.util.Set;

public class EX05 {
    public static void main(String[] args) {
        Set<String> nomes = new HashSet<>();
        nomes.add("Ana");
        nomes.add("Bruno");
        nomes.add("Ana"); // Duplicado ignorado pelo Set

        System.out.println("Conjunto (HashSet): " + nomes);
        System.out.println("Tamanho do HashSet: " + nomes.size());
    }
}