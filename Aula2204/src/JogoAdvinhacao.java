import java.util.Random;
import java.util.Scanner;

public class JogoAdvinhacao {
    public static void main(String[] args) throws Exception {
        Random random = new Random();
        Scanner teclado = new Scanner(System.in);

        int numCorreto = random.nextInt(0, 100);
        int num;

        System.out.println("Tente advinhar o número secreto entre 0 a 100.");

        do {
            System.out.print("Digite o número: ");
            num = teclado.nextInt();

            if (num > numCorreto) {
                System.out.println("Muito Alto! Tente um número menor!");
            } else if (num < numCorreto) {
                System.out.println("Muito baixo! Tente um número maior!");
            } else {
                System.out.println("Parabêns! Você acertou!");
            }
        } while (num != numCorreto);

        teclado.close();
    }
}
