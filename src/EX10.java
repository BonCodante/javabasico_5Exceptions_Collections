@FunctionalInterface
interface Saudacao {
    void dizerOla(String nome);
}

public class EX10 {
    public static void main(String[] args) {
        Saudacao saudacao = nome -> System.out.println("Olá, " + nome + "! Seja bem-vindo(a).");

        saudacao.dizerOla("Guilherme");
        saudacao.dizerOla("Beatriz");
    }
}