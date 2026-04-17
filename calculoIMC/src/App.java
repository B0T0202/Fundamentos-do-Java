import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o seu peso: ");
        double peso = teclado.nextDouble();

        System.out.print("Digite a sua altura: ");
        double altura = teclado.nextDouble();

        double imc = peso / Math.pow(altura, 2);

        System.out.printf("O seu imc é igual a %f", imc);
    }
}
