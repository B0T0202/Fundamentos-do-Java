import java.util.Scanner;

public class Locadora {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a sua idade: ");
        int idade = teclado.nextInt();
        teclado.nextLine();

        System.out.println("Sua CNH é válida?");
        String cnhValida = teclado.nextLine();

        if (idade >= 21 && cnhValida.equals("sim")) {
            System.out.println("Você pode alugar um carro!");
        } else {
            System.out.println("Você não pode alugar um carro!");
        }
    }
}
