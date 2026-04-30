import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        float saldo = 40000f;
        int opcao;

        System.out.println("""
                1. Saldo
                2. Saque
                3. Sair
        """);

        do {
            System.out.print("Digite a opção que deseja executar: ");
            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    System.out.printf("O seu saldo é igual a R$%.2f\n", saldo);
                    break;
                case 2:
                    System.out.print("Digite o valor que deseja sacar: ");
                    float valorSaque = teclado.nextFloat();

                    if (saldo == 0 || valorSaque > saldo) {
                        System.out.println("Desculpe, mas não é possivel realizar essa ação!");
                    } else {
                        saldo -= valorSaque;
                    }

                    break;
                case 3:
                    break;
                default:
                    System.out.println("Valor inválido!");
                    break;
            }
        } while (opcao != 3);

        teclado.close();
    }
}
