public class EX02 {
    public static void main(String[] args) {
        String valido = "123";
        String invalido = "abc";

        try {
            int num1 = Integer.parseInt(valido);
            System.out.println("Número convertido: " + num1);

            int num2 = Integer.parseInt(invalido);
            System.out.println("Número convertido: " + num2);
        } catch (NumberFormatException e) {
            System.out.println("Erro: Formato inválido para conversão em inteiro (" + e.getMessage() + ")");
        }
    }
}