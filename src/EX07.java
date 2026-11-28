import java.util.LinkedList;
import java.util.Queue;

public class EX07 {
    public static void main(String[] args) {
        Queue<String> chamados = new LinkedList<>();
        chamados.offer("Chamado #01 - Sem internet");
        chamados.offer("Chamado #02 - Impressora travada");
        chamados.offer("Chamado #03 - Reset de senha");

        String atendido = chamados.poll();
        System.out.println("Chamado atendido e removido: " + atendido);
        System.out.println("Próximos na fila: " + chamados);
    }
}