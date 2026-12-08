package br.com.cinema.pagamento;

public class PagamentoCartao implements FormaPagamento {

    @Override
    public String getNome() {
        return "Cartão";
    }

    @Override
    public double calcularValorFinal(double valor) {
        return valor;
    }
}
