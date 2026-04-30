public class Nasa {
    public static void main(String[] args) throws Exception {
        System.out.println("Que comece a contagem regressiva para a decolagem!");
        int contador = 10;

        while (contador >= 1) {
            System.out.println(contador);
            contador -= 1;
        }

        System.out.println("FOGO!");
    }
}
