import java.util.Scanner;

public class Senha {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        String senhaCorreta = "senha123";

        System.out.print("Digite a sua senha: ");
        String senha = teclado.nextLine();

        if (senha.equals(senhaCorreta)) {
            System.out.println("A senha digitada é a senha correta!");
        } else {
            System.out.println("A senha digitada está incorreta!");
        }
    }
}
