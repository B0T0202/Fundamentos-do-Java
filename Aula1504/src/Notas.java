public class Notas {
    public static void main(String[] args) throws Exception {
        double nota = 8;

        if (nota >= 9) {
            System.out.println("Desempenho Excelente!");
        } else if (nota >= 7) {
            System.out.println("Passou de ano!");
        } else if (nota >= 5) {
            System.out.println("Você está de exame final!");
        } else {
            System.out.println("Reprovado!");
        }
    }
}
