import java.util.Scanner;

public class TelaSenha {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        String senhaCorreta = "java123";
        String senha = "";

        do {
            System.out.print("Digite a senha: ");
            senha = teclado.nextLine();

            if (!senha.equals(senhaCorreta)) {
                System.out.println("Senha incorreta!");
            }

        } while(!senha.equals(senhaCorreta));

        System.out.println("Acesso Liberado!");

        teclado.close();
    }
}
