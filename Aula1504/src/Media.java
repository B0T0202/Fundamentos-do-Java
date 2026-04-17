import java.util.Scanner;

public class Media {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a primeira nota: ");
        float nota1 = teclado.nextFloat();

        System.out.print("Digite a segunda nota: ");
        float nota2 = teclado.nextFloat();

        float media = (nota1 + nota2)/2;

        if (media >= 9) {
            System.out.println("Excelente desempenho!");
        }

        System.out.printf("Sua média é igual a %.2f", media);
    }
}
