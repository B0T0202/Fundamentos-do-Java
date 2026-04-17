import java.util.Scanner;

public class compraOnline {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor original do produto: ");
        float valorProduto = teclado.nextFloat();

        System.out.print("Digite a porcentagem de desconto: ");
        int desconto = teclado.nextInt();

        float valorDesconto = valorProduto * desconto / 100;
        float valorFinal = valorProduto - valorDesconto;

        System.out.printf("O valor final do produto é igual a %.2f R$", valorFinal);
    }
}
