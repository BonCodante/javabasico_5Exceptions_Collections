import java.util.ArrayList;

public class EX03 {
    public static void main(String[] args) {
        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Guilherme");
        nomes.add("Mariana");
        nomes.add("Carlos");

        System.out.println("Tamanho da lista: " + nomes.size());
        System.out.println("Elemento no índice 1: " + nomes.get(1));
    }
}