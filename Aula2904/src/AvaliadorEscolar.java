import java.util.Scanner;

public class AvaliadorEscolar {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = teclado.nextLine();

        System.out.print("Digite a nota 1 do aluno: ");
        double n1 = teclado.nextDouble();

        System.out.print("Digite a nota 2 do aluno: ");
        double n2 = teclado.nextDouble();

        avaliarAluno(nome, n1, n2);
        teclado.close();
    }

    public static void avaliarAluno(String nome, double nota1, double nota2) {
        double media = (nota1 + nota2)/2;

        if (media >= 7) {
            System.out.printf("O aluno %s foi APROVADO com a média %.2f", nome, media);
        } else {
            System.out.printf("O aluno %s foi REPROVADO com a média %.2f", nome, media);
        }
    }
}
