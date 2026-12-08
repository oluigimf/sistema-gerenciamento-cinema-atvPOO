package br.com.cinema.pagamento;

public class PagamentoPix implements FormaPagamento {
    private double percentualDesconto;

    public PagamentoPix(double percentualDesconto) {
        this.percentualDesconto = percentualDesconto;
    }

    public PagamentoPix() {
        this(5);
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }

    @Override
    public String getNome() {
        return "Pix";
    }

    @Override
    public double calcularValorFinal(double valor) {
        return valor - (valor * percentualDesconto / 100);
    }
}
