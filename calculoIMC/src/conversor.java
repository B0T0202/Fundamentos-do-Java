import java.util.Scanner;

public class conversor {
    public static void main(String[] args) throws Exception {

        int segundos;
        int horas;
        int minutos;
        int segundosRestantes;
        
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o tempo em segundos: ");
        segundos = teclado.nextInt();

        horas = segundos / 3600;
        segundosRestantes = segundos % 3600;
        minutos = segundosRestantes / 60;
        segundosRestantes = segundosRestantes % 60;

        System.out.printf("O tempo é igual a %dh : %dm : %ds", horas, minutos, segundosRestantes);
    }
}
