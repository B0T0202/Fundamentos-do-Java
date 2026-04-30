import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        double nota;
        int frequencia;

        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite a sua nota: ");
        nota = teclado.nextDouble();

        System.out.print("Digite a sua frequência: ");
        frequencia = teclado.nextInt();

        if (nota >= 7 && frequencia >= 75) {
            System.out.println("Aprovado!");
        } else if (nota >= 5 && frequencia >= 75) {
            System.out.println("Recuperação!");
        } else {
            System.out.println("Reprovado!");
        }

        teclado.close();
    }
}
