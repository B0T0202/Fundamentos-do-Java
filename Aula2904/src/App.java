public class App {
    public static void main(String[] args) throws Exception {
        aplicarDesconto("TV", 2000);
    }

    public static void aplicarDesconto(String nomeProduto, double precoOriginal) {
        double desconto = precoOriginal * 0.3;
        double precoFinal = precoOriginal - desconto;

        System.out.println("PROMOÇÃO!");
        System.out.printf("O produto %s caiu de R$ %.2f para R$ %.2f\n", nomeProduto, precoOriginal, precoFinal);
    }
}
