import java.util.Scanner;

public class Biologo {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a quantidade de pernas: ");
        int pernas = teclado.nextInt();

        switch (pernas) {
            case 2:
                System.out.println("O animal é um bípede!");
                break;
            case 4:
                System.out.println("O animal é um quadrupede!");
                break;
            case 6:
                System.out.println("É um inseto!");
                break;
            case 8:
                System.out.println("É um aracnídeo!");
                break;
            case 100:
                System.out.println("É uma centopéia!");
                break;
            default:
                System.out.println("Espécie desconhecida");
        }

        teclado.close();
    }
}
