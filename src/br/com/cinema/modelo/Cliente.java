package br.com.cinema.modelo;

public class Cliente extends Pessoa {
    private String telefone;

    public Cliente(String nome, String cpf, String telefone) {
        super(nome, cpf);
        this.telefone = telefone;
    }

    public Cliente(String nome, String cpf) {
        this(nome, cpf, "Não informado");
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String getTipo() {
        return "Cliente";
    }

    public double calcularValorIngresso(double precoBase) {
        return precoBase;
    }

    @Override
    public String toString() {
        return super.toString() + " | Telefone: " + telefone;
    }
}