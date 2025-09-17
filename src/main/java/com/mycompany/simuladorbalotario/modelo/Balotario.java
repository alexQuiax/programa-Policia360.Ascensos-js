
package com.mycompany.simuladorbalotario.modelo;

import com.mycompany.simuladorbalotario.util.CargadorPreguntas;
import com.mycompany.simuladorbalotario.util.MapeadorTemasArchivos;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Balotario {
    private Map<String, List<Pregunta>> preguntasPorTema;
    private CargadorPreguntas cargador;

    public Balotario() {
        this.preguntasPorTema = new HashMap<>();
        this.cargador = new CargadorPreguntas();
    }

    /**
     * Carga las preguntas de un tema específico desde su archivo CSV
     * si aún no han sido cargadas.
     */
    public void cargarPreguntasDeTema(String tema) {
        if (preguntasPorTema.containsKey(tema)) {
            return; // Ya está cargado
        }
        
        String archivo = MapeadorTemasArchivos.obtenerArchivoPorTema(tema);
        if (archivo == null) {
            System.err.println("⚠️ No se encontró archivo para el tema: " + tema);
            preguntasPorTema.put(tema, new ArrayList<>());
            return;
        }
        
        List<Pregunta> preguntas = cargador.cargarPreguntasDesdeCSV(archivo);
        if (preguntas == null) {
            preguntas = new ArrayList<>();
        }
        preguntasPorTema.put(tema, preguntas);
        System.out.println("✅ Tema '" + tema + "' cargado: " + preguntas.size() + " preguntas");
    }

    /**
     * Retorna todas las preguntas de un tema específico (carga si es necesario)
     */
    public List<Pregunta> obtenerPreguntasPorTema(String tema) {
        if (!preguntasPorTema.containsKey(tema)) {
            cargarPreguntasDeTema(tema);
        }
        return new ArrayList<>(preguntasPorTema.getOrDefault(tema, new ArrayList<>()));
    }

    /**
     * Retorna 'n' preguntas aleatorias de un tema específico.
     * Si no hay suficientes preguntas, retorna todas las disponibles.
     */
    public List<Pregunta> obtenerPreguntasAleatorias(String tema, int n) {
        List<Pregunta> preguntasTema = obtenerPreguntasPorTema(tema);
        
        if (preguntasTema.isEmpty()) {
            return new ArrayList<>();
        }
        
        if (preguntasTema.size() <= n) {
            return new ArrayList<>(preguntasTema);
        }
        
        List<Pregunta> copiaPreguntas = new ArrayList<>(preguntasTema);
        Collections.shuffle(copiaPreguntas, new Random());
        return copiaPreguntas.subList(0, n);
    }

    /**
     * Retorna todos los temas disponibles (basado en el mapeador)
     */
    public List<String> obtenerTodosLosTemas() {
        return new ArrayList<>(MapeadorTemasArchivos.getMapaTemasArchivos().keySet());
    }

    /**
     * Retorna la cantidad de preguntas cargadas para un tema
     */
    public int getCantidadPreguntas(String tema) {
        if (!preguntasPorTema.containsKey(tema)) {
            cargarPreguntasDeTema(tema);
        }
        return preguntasPorTema.get(tema).size();
    }

    /**
     * Verifica si un tema tiene preguntas disponibles
     */
    public boolean tienePreguntas(String tema) {
        return getCantidadPreguntas(tema) > 0;
    }

    /**
     * Limpia las preguntas de un tema específico de la memoria
     */
    public void liberarMemoriaTema(String tema) {
        if (preguntasPorTema.containsKey(tema)) {
            preguntasPorTema.remove(tema);
            System.out.println("🗑️ Memoria liberada para tema: " + tema);
        }
    }

    /**
     * Limpia todos los temas de la memoria
     */
    public void liberarTodaLaMemoria() {
        preguntasPorTema.clear();
        System.out.println("🗑️ Toda la memoria liberada");
    }

    // Getters
    public Map<String, List<Pregunta>> getPreguntasPorTema() {
        return new HashMap<>(preguntasPorTema);
    }

    public int getTotalPreguntasCargadas() {
        int total = 0;
        for (List<Pregunta> preguntas : preguntasPorTema.values()) {
            total += preguntas.size();
        }
        return total;
    }
}