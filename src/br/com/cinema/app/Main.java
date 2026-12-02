package br.com.cinema.app;

import br.com.cinema.modelo.Filme;
import br.com.cinema.modelo.Sala;
import br.com.cinema.servico.Cinema;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Cinema cinema = Cinema.getInstancia();

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarFilme();
                    break;
                case 2:
                    cadastrarSala();
                    break;
                case 5:
                    cinema.listarFilmes();
                    break;
                case 6:
                    cinema.listarSalas();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida ou ainda em desenvolvimento.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("--Sistema de Cinema--");
        System.out.println("1 - Cadastrar filme");
        System.out.println("2 - Cadastrar sala");
        System.out.println("3 - Cadastrar sessão");
        System.out.println("4 - Cadastrar cliente");
        System.out.println("5 - Listar filmes");
        System.out.println("6 - Listar salas");
        System.out.println("7 - Listar sessões");
        System.out.println("8 - Listar clientes");
        System.out.println("9 - Buscar filme");
        System.out.println("10 - Buscar cliente");
        System.out.println("11 - Vender ingresso");
        System.out.println("12 - Listar ingressos vendidos");
        System.out.println("0 - Sair");
    }

    private static void cadastrarFilme() {
        System.out.println("--Cadastro de Filme--");
        String titulo = lerTexto("Título: ");
        int duracao = lerInteiro("Duração (minutos): ");
        if (duracao <= 0) {
            System.out.println("A duração deve ser maior que zero. Cadastro cancelado.");
            return;
        }
        String genero = lerTexto("Gênero (Enter para pular): ");

        Filme filme;
        if (genero.isEmpty()) {
            filme = new Filme(titulo, duracao);
        } else {
            String classificacao = lerTexto("Classificação indicativa: ");
            filme = new Filme(titulo, genero, duracao, classificacao);
        }

        cinema.cadastrarFilme(filme);
        System.out.println("Filme cadastrado com sucesso!");
    }

    private static void cadastrarSala() {
        System.out.println("--Cadastro de Sala--");
        int numero = lerInteiro("Número da sala: ");
        String resposta = lerTexto("Usar o tamanho padrão (5 fileiras x 8 assentos)? (S/N): ");
        Sala sala;
        if (resposta.equalsIgnoreCase("S")) {
            sala = new Sala(numero);
        } else {
            int fileiras = lerInteiro("Quantidade de fileiras (1 a 26): ");
            int assentosPorFileira = lerInteiro("Assentos por fileira: ");
            if (fileiras < 1 || fileiras > 26 || assentosPorFileira < 1) {
                System.out.println("Tamanho inválido. Cadastro cancelado.");
                return;
            }
            sala = new Sala(numero, fileiras, assentosPorFileira);
        }

        cinema.cadastrarSala(sala);
        System.out.println("Sala cadastrada com sucesso! Capacidade: " + sala.getCapacidade() + " lugares.");
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            String entrada = lerTexto(mensagem);
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número inteiro.");
            }
        }
    }
}