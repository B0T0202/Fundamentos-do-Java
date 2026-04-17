import java.util.Scanner;

public class ParOuImpar {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = teclado.nextInt();

        if (num % 2 == 0) {
            System.out.printf("O número %d é par!", num);
        } else {
            System.out.printf("O número %d é impar!", num);
        }
    }
}
