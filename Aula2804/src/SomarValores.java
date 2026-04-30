public class SomarValores {
    public static void main(String[] args) throws Exception {
        somarValores(10, 15);
        somarValores(50, 20);
    }

    public static void somarValores(int a, int b) {
        int c = a + b;

        System.out.printf("O resultado da soma entre %d e %d é igual a %d\n", a, b, c);
    }
}
