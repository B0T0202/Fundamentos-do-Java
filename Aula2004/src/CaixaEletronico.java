import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nomeProduto = teclado.nextLine();

        System.out.print("Digite o valor do produto: ");
        double valorProduto = teclado.nextDouble();

        System.out.print("Digite a quantidade que o cliente está levando: ");
        int quantidade = teclado.nextInt();

        double valorTotal = valorProduto * quantidade;

        System.out.printf("O produto %s custou um total de R$ %.2f", nomeProduto, valorTotal);

        teclado.close();
    }
}
