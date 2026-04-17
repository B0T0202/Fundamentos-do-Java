import java.util.Scanner;

public class Cartao {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        double saldo = 500.0;
        String statusCartao = teclado.nextLine();

        if (saldo >= 100 && statusCartao.equals("ativo")) {
            System.out.println("Pagamento valido!");
        } else if (saldo >= 100 && statusCartao.equals("inativo")) {
            System.out.println("Ligar para o banco!");
        } else {
            System.out.println("Pagamento Inválido!");
        }
    }
}
