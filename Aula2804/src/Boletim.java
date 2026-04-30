import java.util.Scanner;

public class Boletim {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o seu nome: ");
        String nome = teclado.nextLine();

        System.out.print("Digite a sua primeira nota: ");
        float n1 = teclado.nextFloat();

        System.out.print("Digite a sua segunda nota: ");
        float n2 = teclado.nextFloat();

        exibirBoletim(nome, n1, n2);
        teclado.close();
    }

    public static void exibirBoletim(String nome, float n1, float n2) {
        float media = (n1 + n2)/2;

        System.out.printf("O aluno %s ficou com a media %.2f\n", nome, media);
    }
}
