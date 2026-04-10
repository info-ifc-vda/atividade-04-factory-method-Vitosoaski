public abstract class PagamentoFactory {

    public abstract Pagamento criarPagamento();

    public void processarPagamento(double valor) {
        Pagamento pagamento = criarPagamento();
        pagamento.pagar(valor);
    }
}