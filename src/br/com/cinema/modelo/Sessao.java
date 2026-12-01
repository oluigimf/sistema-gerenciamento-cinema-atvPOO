package br.com.cinema.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sessao {
    public static final double PRECO_PADRAO = 30.0;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static int proximoId = 1;

    private int id;
    private Filme filme;
    private Sala sala;
    private LocalDateTime dataHora;
    private double preco;

    public Sessao(Filme filme, Sala sala, LocalDateTime dataHora, double preco) {
        this.id = proximoId++;
        this.filme = filme;
        this.sala = sala;
        this.dataHora = dataHora;
        this.preco = PRECO_PADRAO;
        setPreco(preco);
    }

    public Sessao(Filme filme, Sala sala, LocalDateTime dataHora) {
        this(filme, sala, dataHora, PRECO_PADRAO);
    }

    public int getId() {
        return id;
    }

    public Filme getFilme() {
        return filme;
    }

    public Sala getSala() {
        return sala;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getDataHoraFormatada() {
        return dataHora.format(FORMATO);
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println("Preço inválido. O valor deve ser maior que zero.");
            return;
        }
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Sessão " + id + " | " + filme.getTitulo() + " | Sala " + sala.getNumero() + " | " + getDataHoraFormatada()
                + " | R$ " + String.format("%.2f", preco);
    }
}