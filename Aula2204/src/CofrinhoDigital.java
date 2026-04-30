import java.util.Scanner;

public class CofrinhoDigital {
    public static void main(String[] args) throws Exception {
        System.out.println("=========================");
        System.out.println("      POUPANÇA KIDS      ");
        System.out.println("=========================");

        Scanner teclado = new Scanner(System.in);
        double acumulador = 0;
        double moedas;

        do {
            System.out.print("Digite o valor da moeda: ");
            moedas = teclado.nextDouble();
            acumulador += moedas;
        } while (moedas != 0);

        System.out.printf("Você guardou um total de R$%.2f", acumulador);
        teclado.close();
    }
}
