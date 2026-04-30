import java.util.Scanner;

public class EtiquetaBagagem {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite o seu nome: ");
        String nome = teclado.nextLine();

        System.out.print("Digite o seu destino: ");
        String destino = teclado.nextLine();

        gerarEtiqueta(nome, destino);
        teclado.close();
    }

    public static void gerarEtiqueta(String nome, String destino) {
        System.out.printf("BAGAGEM DE: %s - DESTINO: %s\n", nome, destino);
    }
}
