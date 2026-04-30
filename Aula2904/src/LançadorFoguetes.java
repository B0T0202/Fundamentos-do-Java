public class LançadorFoguetes {
    public static void main(String[] args) throws Exception {
        System.out.println("Preparar sistema...");
        iniciarContagemRegressiva();
        System.out.println("LANÇAMENTO AUTORIZADO!");
    }

    public static void iniciarContagemRegressiva() {
        for (int i = 5; i >= 1; i--) {
            System.out.println(i);
        }
    }
}
