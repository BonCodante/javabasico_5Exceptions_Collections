import java.util.HashMap;
import java.util.Map;

public class EX06 {
    public static void main(String[] args) {
        Map<String, Integer> estoque = new HashMap<>();
        estoque.put("Teclado", 15);
        estoque.put("Mouse", 30);
        estoque.put("Monitor", 8);

        String produtoBuscado = "Mouse";
        System.out.println("Quantidade em estoque (" + produtoBuscado + "): " + estoque.get(produtoBuscado));
    }
}