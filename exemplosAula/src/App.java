import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        String nome;
        int idade;
        double altura;
        String cidade;

        Scanner teclado = new Scanner(System.in);

        System.out.print("Qual é o seu nome: ");
        nome = teclado.nextLine();
        System.out.println("Olá " + nome);

        System.out.print("Qual é a sua idade: ");
        idade = teclado.nextInt();
        System.out.println("Você tem " + idade + " anos");

        System.out.print("Qual é a sua altura: ");
        altura = teclado.nextDouble();
        System.out.println("Você mede: " + altura);

        teclado.nextLine();

        System.out.print("Qual é a sua cidade: ");
        cidade = teclado.nextLine();
        System.out.println("Você mora em " + cidade);
    }
}
