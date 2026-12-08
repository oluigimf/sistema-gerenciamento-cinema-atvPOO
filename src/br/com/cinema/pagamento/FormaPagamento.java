package br.com.cinema.pagamento;

public interface FormaPagamento {
    String getNome();

    double calcularValorFinal(double valor);
}