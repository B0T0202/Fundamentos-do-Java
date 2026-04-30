import java.util.Scanner;

public class TabuadaComMetodo {
    public static void main(String[] args) throws Exception{
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = teclado.nextInt();
        gerarTabuada(num);

        teclado.close();
    }

    public static void gerarTabuada(int num) {
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d\n", num, i, num*i);
        }
    }
}
