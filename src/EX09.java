public class EX09 {
    public static void main(String[] args) {
        String precoTexto = "199.90";
        double preco = Double.parseDouble(precoTexto);

        System.out.println("Valor convertido: " + preco);
        System.out.println("Com acréscimo de 10.0: " + (preco + 10.0));
    }
}