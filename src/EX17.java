import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class EX17 {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(Arrays.asList(42, 7, 19, 3, 88, 15));

        Collections.sort(numeros);
        System.out.println("Ordem crescente: " + numeros);

        numeros.sort(Collections.reverseOrder());
        System.out.println("Ordem decrescente: " + numeros);
    }
}