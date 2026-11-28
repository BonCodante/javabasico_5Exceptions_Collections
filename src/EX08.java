import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EX08 {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(10, 20, 30, 40, 50);

        Iterator<Integer> iterator = numeros.iterator();
        while (iterator.hasNext()) {
            Integer numero = iterator.next();
            System.out.println("Item: " + numero);
        }
    }
}