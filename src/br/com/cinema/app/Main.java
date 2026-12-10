package br.com.cinema.app;

import br.com.cinema.modelo.Cliente;
import br.com.cinema.modelo.ClienteEstudante;
import br.com.cinema.modelo.Filme;
import br.com.cinema.modelo.Ingresso;
import br.com.cinema.modelo.Sala;
import br.com.cinema.modelo.Sessao;
import br.com.cinema.pagamento.FormaPagamento;
import br.com.cinema.pagamento.PagamentoCartao;
import br.com.cinema.pagamento.PagamentoPix;
import br.com.cinema.servico.Cinema;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Cinema cinema = Cinema.getInstancia();
    private static DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void main(String[] args) {
        carregarDadosIniciais();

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
                case 3:
                    cadastrarSessao();
                    break;
                case 4:
                    cadastrarCliente();
                    break;
                case 5:
                    cinema.listarFilmes();
                    break;
                case 6:
                    cinema.listarSalas();
                    break;
                case 7:
                    cinema.listarSessoes();
                    break;
                case 8:
                    cinema.listarClientes();
                    break;
                case 9:
                    buscarFilme();
                    break;
                case 10:
                    buscarCliente();
                    break;
                case 11:
                    venderIngresso();
                    break;
                case 12:
                    cinema.listarIngressos();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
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
        if (cinema.buscarSala(numero) != null) {
            System.out.println("Já existe uma sala com este número.");
            return;
        }

        String resposta = lerSimNao("Usar o tamanho padrão (5 fileiras x 8 assentos)? (S/N): ");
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

    private static void cadastrarSessao() {
        System.out.println("--Cadastro de Sessão--");
        cinema.listarFilmes();
        Filme filme = cinema.buscarFilme(lerTexto("Título do filme: "));
        if (filme == null) {
            System.out.println("Filme não encontrado.");
            return;
        }

        cinema.listarSalas();
        Sala sala = cinema.buscarSala(lerInteiro("Número da sala: "));
        if (sala == null) {
            System.out.println("Sala não encontrada.");
            return;
        }

        LocalDateTime dataHora = lerDataHora("Data e hora (dd/MM/aaaa HH:mm): ");
        double preco = lerDouble("Preço do ingresso (0 para o padrão de R$ 30,00): ");

        Sessao sessao;
        if (preco <= 0) {
            sessao = new Sessao(filme, sala, dataHora);
        } else {
            sessao = new Sessao(filme, sala, dataHora, preco);
        }

        cinema.cadastrarSessao(sessao);
        System.out.println("Sessão " + sessao.getId() + " cadastrada com sucesso!");
    }

    private static void cadastrarCliente() {
        System.out.println("--Cadastro de Cliente--");
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        if (cinema.buscarCliente(cpf) != null) {
            System.out.println("Já existe um cliente com este CPF.");
            return;
        }

        String telefone = lerTexto("Telefone (Enter para pular): ");
        String estudante = lerTexto("É estudante? (S/N): ");

        Cliente cliente;
        if (estudante.equalsIgnoreCase("S")) {
            String instituicao = lerTexto("Instituição de ensino: ");
            if (telefone.isEmpty()) {
                cliente = new ClienteEstudante(nome, cpf, instituicao);
            } else {
                cliente = new ClienteEstudante(nome, cpf, telefone, instituicao);
            }
        } else {
            if (telefone.isEmpty()) {
                cliente = new Cliente(nome, cpf);
            } else {
                cliente = new Cliente(nome, cpf, telefone);
            }
        }

        cinema.cadastrarCliente(cliente);
        System.out.println(cliente.getTipo() + " cadastrado com sucesso!");
    }

    private static void buscarFilme() {
        System.out.println("--Busca de Filme--");
        String titulo = lerTexto("Título (ou parte dele, Enter para listar todos): ");
        if (titulo.isEmpty()) {
            cinema.listarFilmes();
            return;
        }
        Filme filme = cinema.buscarFilme(titulo);
        if (filme == null) {
            System.out.println("Nenhum filme encontrado.");
            return;
        }
        System.out.println(filme);
        System.out.println("Sessões deste filme:");
        cinema.listarSessoes(filme);
    }

    private static void buscarCliente() {
        System.out.println("--Busca de Cliente--");
        Cliente cliente = cinema.buscarCliente(lerTexto("CPF: "));
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        System.out.println(cliente);
    }

    private static void venderIngresso() {
        System.out.println("--Venda de Ingresso--");
        cinema.listarSessoes();
        Sessao sessao = cinema.buscarSessao(lerInteiro("Número da sessão: "));
        if (sessao == null) {
            System.out.println("Sessão não encontrada.");
            return;
        }
        if (sessao.getAssentosDisponiveis() == 0) {
            System.out.println("Sessão esgotada.");
            return;
        }

        Cliente cliente = cinema.buscarCliente(lerTexto("CPF do cliente: "));
        if (cliente == null) {
            System.out.println("Cliente não encontrado. Cadastre o cliente antes da compra.");
            return;
        }

        sessao.exibirMapaAssentos();
        String codigoAssento = lerTexto("Assento escolhido (ex.: B3): ");

        System.out.println("Forma de pagamento: 1 - Pix (5% de desconto) | 2 - Cartão");
        int opcaoPagamento = lerInteiro("Opção: ");
        FormaPagamento formaPagamento;
        if (opcaoPagamento == 1) {
            formaPagamento = new PagamentoPix();
        } else if (opcaoPagamento == 2) {
            formaPagamento = new PagamentoCartao();
        } else {
            System.out.println("Forma de pagamento inválida. Venda cancelada.");
            return;
        }

        Ingresso ingresso = cinema.venderIngresso(sessao, cliente, codigoAssento, formaPagamento);
        if (ingresso != null) {
            System.out.println("Venda realizada com sucesso!");
            ingresso.exibirComprovante();
        }
    }

    private static void carregarDadosIniciais() {
        Filme filme1 = new Filme("Interestelar", "Ficção científica", 169, "10 anos");
        Filme filme2 = new Filme("Divertida Mente 2", "Animação", 96, "Livre");
        Filme filme3 = new Filme("Ainda Estou Aqui", 137);
        cinema.cadastrarFilme(filme1);
        cinema.cadastrarFilme(filme2);
        cinema.cadastrarFilme(filme3);

        Sala sala1 = new Sala(1);
        Sala sala2 = new Sala(2, 4, 6);
        cinema.cadastrarSala(sala1);
        cinema.cadastrarSala(sala2);

        cinema.cadastrarSessao(new Sessao(filme1, sala1, LocalDateTime.of(2026, 12, 10, 19, 30), 32.0));
        cinema.cadastrarSessao(new Sessao(filme2, sala2, LocalDateTime.of(2026, 12, 10, 15, 0)));
        cinema.cadastrarSessao(new Sessao(filme3, sala1, LocalDateTime.of(2026, 12, 11, 20, 0), 28.0));

        cinema.cadastrarCliente(new Cliente("Ana Souza", "111.111.111-11", "(48) 99999-1111"));
        cinema.cadastrarCliente(new ClienteEstudante("Bruno Lima", "222.222.222-22", "IFSC"));
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private static String lerSimNao(String mensagem) {
        while (true) {
            String resposta = lerTexto(mensagem);
            if (resposta.equalsIgnoreCase("S") || resposta.equalsIgnoreCase("N")) {
                return resposta;
            }
            System.out.println("Resposta inválida. Digite S ou N.");
        }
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

    private static double lerDouble(String mensagem) {
        while (true) {
            String entrada = lerTexto(mensagem).replace(",", ".");
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número.");
            }
        }
    }

    private static LocalDateTime lerDataHora(String mensagem) {
        while (true) {
            String entrada = lerTexto(mensagem);
            try {
                LocalDateTime dataHora = LocalDateTime.parse(entrada, formatoData);
                if (dataHora.isBefore(LocalDateTime.now())) {
                    System.out.println("A data e a hora da sessão não podem estar no passado.");
                } else {
                    return dataHora;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/aaaa HH:mm.");
            }
        }
    }
}