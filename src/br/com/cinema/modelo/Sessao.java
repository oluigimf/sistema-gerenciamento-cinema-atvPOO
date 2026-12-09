package br.com.cinema.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Sessao {
    public static final double PRECO_PADRAO = 30.0;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static int proximoId = 1;

    private int id;
    private Filme filme;
    private Sala sala;
    private LocalDateTime dataHora;
    private double preco;
    private List<Ingresso> ingressos;

    public Sessao(Filme filme, Sala sala, LocalDateTime dataHora, double preco) {
        this.id = proximoId++;
        this.filme = filme;
        this.sala = sala;
        this.dataHora = dataHora;
        this.preco = PRECO_PADRAO;
        setPreco(preco);
        this.ingressos = new ArrayList<>();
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

    public void adicionarIngresso(Ingresso ingresso) {
        ingressos.add(ingresso);
    }

    public boolean isAssentoOcupado(Assento assento) {
        for (Ingresso ingresso : ingressos) {
            if (ingresso.getAssento() == assento) {
                return true;
            }
        }
        return false;
    }

    public int getAssentosDisponiveis() {
        return sala.getCapacidade() - ingressos.size();
    }

    public void exibirMapaAssentos() {
        System.out.println("Mapa de assentos da sessão " + id + " (XX = ocupado):");
        for (int i = 0; i < sala.getFileiras(); i++) {
            char fileira = (char) ('A' + i);
            for (int j = 1; j <= sala.getAssentosPorFileira(); j++) {
                Assento assento = sala.buscarAssento(fileira, j);
                if (isAssentoOcupado(assento)) {
                    System.out.print("[ XX]");
                } else {
                    System.out.printf("[%3s]", assento.getCodigo());
                }
            }
            System.out.println();
        }
    }

    @Override
    public String toString() {
        return "Sessão " + id + " | " + filme.getTitulo() + " | Sala " + sala.getNumero() + " | " + getDataHoraFormatada()
                + " | R$ " + String.format("%.2f", preco) + " | Assentos livres: " + getAssentosDisponiveis();
    }
}