import java.util.Scanner;

public class filaBanco {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Digite a sua idade: ");
        int idade = teclado.nextInt();

        teclado.nextLine();

        System.out.println("Você é gestante? (sim/não)");
        String eGestante = teclado.nextLine();

        System.out.println("Você possui alguma deficiencia? (sim/não)");
        String ePCD = teclado.nextLine();

        if (idade >= 65 || eGestante.equals("sim") || ePCD.equals("sim")) {
            System.out.println("Vai para a fila de prioridade!");
        } else {
            System.out.println("Vai para a fila comum!");
        }
    }
}
