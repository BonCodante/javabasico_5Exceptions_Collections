public class EX11 {
    public static void main(String[] args) {
        try {
            validarIdade(25);
            validarIdade(-3);
        } catch (IllegalArgumentException e) {
            System.out.println("Validação falhou: " + e.getMessage());
        }
    }

    public static void validarIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa: " + idade);
        }
        System.out.println("Idade válida: " + idade + " anos.");
    }
}