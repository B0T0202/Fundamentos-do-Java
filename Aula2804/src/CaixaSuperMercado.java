import java.util.Scanner;

public class CaixaSuperMercado {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        float valorTotal = 0;
        float valor;

        do {
            System.out.print("Digite o valor do produto: ");
            valor = teclado.nextFloat();

            if (valor > 0) {
                valorTotal += valor;
            }
        } while (valor >= 0);

        if (valorTotal > 200) {
            double desconto = valorTotal * 0.10;
            valorTotal -= desconto;
        }

        System.out.printf("O valor total das compras é igual a: %.2f", valorTotal);
        teclado.close();
    }
}
