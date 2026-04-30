import java.util.Scanner;

public class Inspetor {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        int aprovado = 0;
        int reprovado = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("A peça passou no teste? (s/n)");
            String opcao = teclado.nextLine();

            if (opcao.equals("s")) {
                aprovado++;
            } else if (opcao.equals("n")) {
                reprovado++;
            } else {
                throw new Exception("Opção inválida");
            }
        }

        System.out.printf("Quantidade de peças aprovadas: %d\n", aprovado);
        System.out.printf("Quantidade de peças reprovadas: %d", reprovado);
        teclado.close();
    }
}
