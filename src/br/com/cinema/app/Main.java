package br.com.cinema.app;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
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
