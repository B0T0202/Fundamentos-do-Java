import java.util.Scanner;

public class RadarVelocidade {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        int velocidadePermitida = 80;

        System.out.print("Digite a velocidade que o carro passou: ");
        int velocidadeUltrapassada = teclado.nextInt();

        if (velocidadeUltrapassada > velocidadePermitida) {
            System.out.println("Multado! você excedeu o limite!");
        } else {
            System.out.println("Velocidade dentro do limite. Boa viajem!");
        }

        teclado.close();
    }
}
