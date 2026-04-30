import java.util.Scanner;

public class Cinema {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a sua idade: ");
        int idade = teclado.nextInt();
        teclado.nextLine();

        System.out.println("Você é estudante? (sim ou não)");
        String eEstudante = teclado.nextLine();

        if (idade >= 60 || eEstudante.equals("sim")) {
            System.out.println("Tem direito a meia entrada (R$20,00)");
        } else {
            System.out.println("Vai pagar preço cheio (R$ 40,00)");
        }

        teclado.close();
    }
}
