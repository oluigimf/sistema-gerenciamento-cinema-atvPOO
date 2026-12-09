package br.com.cinema.modelo;

import br.com.cinema.pagamento.FormaPagamento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ingresso {
    private static int proximoNumero = 1;

    private int numero;
    private Sessao sessao;
    private Assento assento;
    private Cliente cliente;
    private FormaPagamento formaPagamento;
    private double valorPago;
    private LocalDateTime dataCompra;

    public Ingresso(Sessao sessao, Assento assento, Cliente cliente, FormaPagamento formaPagamento) {
        this.numero = proximoNumero++;
        this.sessao = sessao;
        this.assento = assento;
        this.cliente = cliente;
        this.formaPagamento = formaPagamento;

        double valorCliente = cliente.calcularValorIngresso(sessao.getPreco());
        this.valorPago = formaPagamento.calcularValorFinal(valorCliente);
        this.dataCompra = LocalDateTime.now();
    }

    public int getNumero() {
        return numero;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public Assento getAssento() {
        return assento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public double getValorPago() {
        return valorPago;
    }

    public LocalDateTime getDataCompra() {
        return dataCompra;
    }

    public void exibirComprovante() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("--Comprovante do Ingresso " + numero + "--");
        System.out.println("Filme: " + sessao.getFilme().getTitulo());
        System.out.println("Sala: " + sessao.getSala().getNumero() + " | Sessão: " + sessao.getDataHoraFormatada());
        System.out.println("Assento: " + assento.getCodigo());
        System.out.println("Cliente: " + cliente.getNome() + " (" + cliente.getTipo() + ")");
        System.out.println("Pagamento: " + formaPagamento.getNome());
        System.out.printf("Valor pago: R$ %.2f%n", valorPago);
        System.out.println("Compra realizada em: " + dataCompra.format(formato));
    }

    @Override
    public String toString() {
        return "Ingresso " + numero + " | " + sessao.getFilme().getTitulo() + " | " + sessao.getDataHoraFormatada()
                + " | Assento " + assento.getCodigo() + " | " + cliente.getNome() + " (" + cliente.getTipo() + ")"
                + " | " + formaPagamento.getNome() + " | R$ " + String.format("%.2f", valorPago);
    }
}
