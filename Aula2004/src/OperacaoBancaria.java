import java.util.Scanner;

public class OperacaoBancaria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        float saldo = 5000.00f;

        System.out.println("""
                1 - Consultar Saldo
                2 - Fazer PIX
                3 - Falar com Atendente
                """);

        System.out.print("Digite a opção: ");
        int opcao = teclado.nextInt();

        switch (opcao) {
            case 1:
                System.out.printf("O seu saldo é igual a %.2f\n", saldo);
                break;
            case 2:
                System.out.println("Iniciando PIX!");
                break;
            case 3:
                System.out.println("Falando com o atendente!");
                break;
            default:
                System.out.println("Opção inválida!");
        }

        teclado.close();
    }
}
