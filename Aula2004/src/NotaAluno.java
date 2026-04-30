import java.util.Scanner;

public class NotaAluno {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        double n1 = teclado.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double n2 = teclado.nextDouble();

        double media = (n1 + n2)/2;

        if (media >= 7) {
            System.out.println("Aprovado!");
        } else if (media >= 5) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado!");
        }

        teclado.close();
    }
}
