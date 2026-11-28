public class EX12 {
    public static void main(String[] args) {
        String entrada = "45a";

        try {
            int numero = Integer.parseInt(entrada);
            System.out.println("Sucesso: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Erro ao converter '" + entrada + "'.");
        } finally {
            System.out.println("Bloco finally executado: tentativa de conversão finalizada.");
        }
    }
}