public class Main {
    public static void main(String[] args) {
        PagamentoFactory pf = new PixFactory();
        pf.processarPagamento(91.9);

        PagamentoFactory cf = new CartaoFactory();
        cf.processarPagamento(150.0);
    }
}