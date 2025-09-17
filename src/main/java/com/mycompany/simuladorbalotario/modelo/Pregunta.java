
package com.mycompany.simuladorbalotario.modelo;

import java.util.List;

public class Pregunta {
    private int id;
    private String tema;
    private String enunciado;
    private List<Alternativa> alternativas;
    private int respuestaCorrecta; // índice de la alternativa correcta (1-5)
    private String ubicacion;
    private int codigo;

    public Pregunta(int id, String tema, String enunciado, List<Alternativa> alternativas,
                    int respuestaCorrecta, String ubicacion, int codigo) {
        this.id = id;
        this.tema = tema;
        this.enunciado = enunciado;
        this.alternativas = alternativas;
        this.respuestaCorrecta = respuestaCorrecta;
        this.ubicacion = ubicacion;
        this.codigo = codigo;
    }

    // Getters y setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public List<Alternativa> getAlternativas() {
        return alternativas;
    }

    public void setAlternativas(List<Alternativa> alternativas) {
        this.alternativas = alternativas;
    }

    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public void setRespuestaCorrecta(int respuestaCorrecta) {
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
}
