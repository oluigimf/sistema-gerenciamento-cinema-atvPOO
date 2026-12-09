package br.com.cinema.servico;

import br.com.cinema.modelo.Assento;
import br.com.cinema.modelo.Cliente;
import br.com.cinema.modelo.Filme;
import br.com.cinema.modelo.Ingresso;
import br.com.cinema.modelo.Sala;
import br.com.cinema.modelo.Sessao;
import br.com.cinema.pagamento.FormaPagamento;

import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private static Cinema instancia;

    private List<Filme> filmes;
    private List<Sala> salas;
    private List<Sessao> sessoes;
    private List<Cliente> clientes;
    private List<Ingresso> ingressos;

    private Cinema() {
        filmes = new ArrayList<>();
        salas = new ArrayList<>();
        sessoes = new ArrayList<>();
        clientes = new ArrayList<>();
        ingressos = new ArrayList<>();
    }

    public static Cinema getInstancia() {
        if (instancia == null) {
            instancia = new Cinema();
        }
        return instancia;
    }

    public void cadastrarFilme(Filme filme) {
        filmes.add(filme);
    }

    public void cadastrarSala(Sala sala) {
        salas.add(sala);
    }

    public void cadastrarSessao(Sessao sessao) {
        sessoes.add(sessao);
    }

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public Filme buscarFilme(String titulo) {
        for (Filme filme : filmes) {
            if (filme.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                return filme;
            }
        }
        return null;
    }

    public Sala buscarSala(int numero) {
        for (Sala sala : salas) {
            if (sala.getNumero() == numero) {
                return sala;
            }
        }
        return null;
    }

    public Sessao buscarSessao(int id) {
        for (Sessao sessao : sessoes) {
            if (sessao.getId() == id) {
                return sessao;
            }
        }
        return null;
    }

    public Cliente buscarCliente(String cpf) {
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        return null;
    }

    public void listarFilmes() {
        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }
        for (Filme filme : filmes) {
            System.out.println(filme);
        }
    }

    public void listarSalas() {
        if (salas.isEmpty()) {
            System.out.println("Nenhuma sala cadastrada.");
            return;
        }
        for (Sala sala : salas) {
            System.out.println(sala);
        }
    }

    public void listarSessoes() {
        if (sessoes.isEmpty()) {
            System.out.println("Nenhuma sessão cadastrada.");
            return;
        }
        for (Sessao sessao : sessoes) {
            System.out.println(sessao);
        }
    }

    public void listarSessoes(Filme filme) {
        boolean encontrou = false;
        for (Sessao sessao : sessoes) {
            if (sessao.getFilme() == filme) {
                System.out.println(sessao);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhuma sessão cadastrada para este filme.");
        }
    }

    public void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }
    }

    public Ingresso venderIngresso(Sessao sessao, Cliente cliente, String codigoAssento, FormaPagamento formaPagamento) {
        Assento assento = sessao.getSala().buscarAssento(codigoAssento);
        if (assento == null) {
            System.out.println("Assento inexistente nesta sala.");
            return null;
        }
        if (sessao.isAssentoOcupado(assento)) {
            System.out.println("O assento " + assento.getCodigo() + " já está ocupado.");
            return null;
        }

        Ingresso ingresso = new Ingresso(sessao, assento, cliente, formaPagamento);
        sessao.adicionarIngresso(ingresso);
        ingressos.add(ingresso);
        return ingresso;
    }

    public void listarIngressos() {
        if (ingressos.isEmpty()) {
            System.out.println("Nenhum ingresso vendido.");
            return;
        }
        double total = 0;
        for (Ingresso ingresso : ingressos) {
            System.out.println(ingresso);
            total += ingresso.getValorPago();
        }
        System.out.printf("Total arrecadado: R$ %.2f%n", total);
    }
}