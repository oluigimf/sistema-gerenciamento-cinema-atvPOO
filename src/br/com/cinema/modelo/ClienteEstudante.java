package br.com.cinema.modelo;

public class ClienteEstudante extends Cliente {
    private String instituicao;

    public ClienteEstudante(String nome, String cpf, String telefone, String instituicao) {
        super(nome, cpf, telefone);
        this.instituicao = instituicao;
    }

    public ClienteEstudante(String nome, String cpf, String instituicao) {
        super(nome, cpf);
        this.instituicao = instituicao;
    }

    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        this.instituicao = instituicao;
    }

    @Override
    public String getTipo() {
        return "Estudante";
    }

    @Override
    public double calcularValorIngresso(double precoBase) {
        return precoBase / 2;
    }

    @Override
    public String toString() {
        return super.toString() + " | Instituição: " + instituicao;
    }
}