public class RepetidorPalavras {
    public static void main(String[] args) throws Exception {
        imprimirRepetido("Java", 3);
        imprimirRepetido("Estudando", 5);
    }

    public static void imprimirRepetido(String palavra, int quantidade) {
        for (int i = 0; i < quantidade; i++) {
            System.out.println(palavra);
        }
    }
}
