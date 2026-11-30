package br.com.cinema.modelo;

public class Assento {
    private char fileira;
    private int numero;

    public Assento(char fileira, int numero) {
        this.fileira = Character.toUpperCase(fileira);
        this.numero = numero;
    }

    public char getFileira() {
        return fileira;
    }

    public int getNumero() {
        return numero;
    }

    public String getCodigo() {
        return "" + fileira + numero;
    }

    @Override
    public String toString() {
        return getCodigo();
    }
}