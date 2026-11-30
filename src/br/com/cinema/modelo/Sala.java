package br.com.cinema.modelo;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private int numero;
    private int fileiras;
    private int assentosPorFileira;
    private List<Assento> assentos;

    public Sala(int numero, int fileiras, int assentosPorFileira) {
        this.numero = numero;
        this.fileiras = fileiras;
        this.assentosPorFileira = assentosPorFileira;
        this.assentos = new ArrayList<>();

        for (int i = 0; i < fileiras; i++) {
            char letraFileira = (char) ('A' + i);
            for (int j = 1; j <= assentosPorFileira; j++) {
                assentos.add(new Assento(letraFileira, j));
            }
        }
    }

    public Sala(int numero) {
        this(numero, 5, 8);
    }

    public int getNumero() {
        return numero;
    }

    public int getFileiras() {
        return fileiras;
    }

    public int getAssentosPorFileira() {
        return assentosPorFileira;
    }

    public int getCapacidade() {
        return assentos.size();
    }

    public Assento buscarAssento(String codigo) {
        for (Assento assento : assentos) {
            if (assento.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return assento;
            }
        }
        return null;
    }

    public Assento buscarAssento(char fileira, int numero) {
        return buscarAssento("" + fileira + numero);
    }

    @Override
    public String toString() {
        return "Sala " + numero + " | " + fileiras + " fileiras x " + assentosPorFileira + " assentos | Capacidade: " + getCapacidade() + " lugares";
    }
}