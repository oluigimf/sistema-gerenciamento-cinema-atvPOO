package br.com.cinema.modelo;

public class Filme {
    private String titulo;
    private String genero;
    private int duracaoMinutos;
    private String classificacao;

    public Filme(String titulo, String genero, int duracaoMinutos, String classificacao) {
        this.titulo = titulo;
        this.genero = genero;
        setDuracaoMinutos(duracaoMinutos);
        this.classificacao = classificacao;
    }

    public Filme(String titulo, int duracaoMinutos) {
        this(titulo, "Não informado", duracaoMinutos, "Livre");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public void setDuracaoMinutos(int duracaoMinutos) {
        if (duracaoMinutos <= 0) {
            System.out.println("Duração inválida. O valor deve ser maior que zero.");
            return;
        }
        this.duracaoMinutos = duracaoMinutos;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    @Override
    public String toString() {
        return titulo + " | Gênero: " + genero + " | Duração: " + duracaoMinutos + " min | Classificação: " + classificacao;
    }
}