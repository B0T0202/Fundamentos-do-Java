import java.util.Scanner;

public class Acumulador {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        float valorTotal = 0;

        for (int i = 1; i <= 5; i++){
            System.out.print("Digite o valor do produto: ");
            float valorProduto = teclado.nextFloat();
            valorTotal += valorProduto;
        }

        System.out.printf("O valor total do produto é R$%.2f", valorTotal);
        teclado.close();
    }
}
