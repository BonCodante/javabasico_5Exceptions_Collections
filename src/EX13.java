public class EX13 {
    public static void main(String[] args) {
        String[] dados = {"10", "20", "xyz"};

        try {
            int numero = Integer.parseInt(dados[2]); // Troque para dados[5] para testar ArrayIndexOutOfBoundsException
            System.out.println("Valor: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Erro de formato numérico: o texto não é um número válido.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro de índice: posição fora dos limites do array.");
        }
    }
}