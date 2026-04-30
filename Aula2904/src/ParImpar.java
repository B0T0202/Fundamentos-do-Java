public class ParImpar {
    public static void main(String[] args) throws Exception {
        System.out.println(ePar(2));
        System.out.println(ePar(5));
    }

    public static boolean ePar(int numero) {
        if (numero % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}
