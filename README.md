Sistema de Cinema

Trabalho da disciplina de Programação Orientada a Objetos do curso de Análise e Desenvolvimento de Sistemas do IFSC.

Sistema em console, feito em Java, para gerenciar um cinema: cadastro de filmes, salas, sessões e clientes, e venda de ingressos com escolha de assento.

Integrantes:

- Eduardo Wundervald
- Matheus Demarco
- Luigi Franzosi

Funcionalidades:

- Cadastro de filmes, salas, sessões e clientes (cliente comum ou estudante)
- Listagem de filmes, salas, sessões, clientes e ingressos vendidos
- Busca de filme pelo título (mostra as sessões do filme) e de cliente pelo CPF
- Venda de ingresso: escolha da sessão, do cliente, do assento no mapa da sala e da forma de pagamento
- Estudante paga meia-entrada
- Pagamento no Pix tem 5% de desconto

O sistema já inicia com alguns filmes, salas, sessões e clientes de exemplo para facilitar os testes (clientes: CPF 111.111.111-11 e 222.222.222-22).

Estrutura

O código fica em src/br/com/cinema/:

- app – Main, com o menu do sistema
- modelo – Filme, Sala, Assento, Sessao, Pessoa, Cliente, ClienteEstudante e Ingresso
- pagamento – interface FormaPagamento e as classes PagamentoPix e PagamentoCartao (padrão Strategy)
- servico – Cinema, que guarda todos os cadastros (padrão Singleton)

Como executar

Requisito: JDK 8 ou superior (testado com o JDK 21).

IntelliJ: abra a pasta do projeto, marque a pasta src como Sources Root (botão direito > Mark Directory as > Sources Root), se ela ainda não estiver marcada, e execute a classe br.com.cinema.app.Main.

Terminal (na pasta do projeto):
javac -encoding UTF-8 -d out -sourcepath src src/br/com/cinema/app/Main.java
java -cp out br.com.cinema.app.Main
