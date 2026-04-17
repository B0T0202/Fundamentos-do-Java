import java.util.Scanner;

public class restaurante {
    public static void main(String[] args) throws Exception{
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor total da conta: ");
        float totValor = teclado.nextFloat();

        System.out.print("Digite o número de pessoas: ");
        int numPessoas = teclado.nextInt();

        System.out.print("Digite a porcentagem da taxa de servico: ");
        int porcentagem = teclado.nextInt();

        float valorFinal = totValor + (totValor * porcentagem / 100);
        float pagamento = valorFinal / numPessoas;

        System.out.printf("Cada pessoa devera pagar %.2f R$", pagamento);
    }
}
