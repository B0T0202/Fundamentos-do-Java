public class Tabuada {
    public static void main(String[] args) throws Exception {
        int cont = 1;

        System.out.println("Tabuada do número 7");
        
        while (cont <= 10) {
            System.out.printf("7 x %d = %d\n", cont, cont * 7);
            cont++;
        }
    }
}
