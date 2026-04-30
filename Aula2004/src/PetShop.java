import java.util.Scanner;

public class PetShop {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        double valorOriginal = 50;

        System.out.println("Hoje é quarta feira? (sim ou não)");
        String eQuartaFeira = teclado.nextLine();

        System.out.println("Você é cliente VIP? (sim ou não)");
        String eClienteVIP = teclado.nextLine();

        if (eQuartaFeira.equals("sim") || eClienteVIP.equals("sim")) {
            double valorComDesconto = valorOriginal - (valorOriginal * 20 / 100);

            System.out.printf("O cliente irá pagar %.2f", valorComDesconto);
        } else {
            System.out.printf("O cliente irá pagar %.2f", valorOriginal);
        }

        teclado.close();
    }
}
