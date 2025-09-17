package com.mycompany.simuladorbalotario.modelo;

public class Alternativa {
    private int numero;       // Ej: 1, 2, 3, 4, 5
    private String texto;

    public Alternativa(int numero, String texto) {
        this.numero = numero;
        this.texto = texto;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
