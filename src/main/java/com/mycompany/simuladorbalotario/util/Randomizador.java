
package com.mycompany.simuladorbalotario.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Randomizador {

    /**
     * Retorna una lista con 'n' elementos aleatorios sin repetición de la lista original.
     * Si la lista original tiene menos de 'n' elementos, retorna una copia de la lista original.
     * 
     * @param <T> Tipo de elementos en la lista
     * @param listaOriginal Lista de la cual seleccionar elementos aleatorios
     * @param n Número de elementos a seleccionar
     * @return Lista con 'n' elementos aleatorios
     */
    public static <T> List<T> seleccionarAleatorios(List<T> listaOriginal, int n) {
        if (listaOriginal == null || listaOriginal.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Si la lista tiene menos elementos de los solicitados, retornar todos
        if (listaOriginal.size() <= n) {
            return new ArrayList<>(listaOriginal);
        }
        
        // Crear una copia para no modificar la lista original
        List<T> copiaLista = new ArrayList<>(listaOriginal);
        
        // Mezclar la lista de forma aleatoria
        Collections.shuffle(copiaLista, new Random());
        
        // Retornar los primeros 'n' elementos
        return new ArrayList<>(copiaLista.subList(0, n));
    }

    /**
     * Versión sobrecargada que permite especificar una semilla para el randomizador
     * (útil para pruebas o reproducibilidad).
     * 
     * @param <T> Tipo de elementos en la lista
     * @param listaOriginal Lista de la cual seleccionar elementos aleatorios
     * @param n Número de elementos a seleccionar
     * @param seed Semilla para el generador de números aleatorios
     * @return Lista con 'n' elementos aleatorios
     */
    public static <T> List<T> seleccionarAleatorios(List<T> listaOriginal, int n, long seed) {
        if (listaOriginal == null || listaOriginal.isEmpty()) {
            return new ArrayList<>();
        }
        
        if (listaOriginal.size() <= n) {
            return new ArrayList<>(listaOriginal);
        }
        
        List<T> copiaLista = new ArrayList<>(listaOriginal);
        Collections.shuffle(copiaLista, new Random(seed));
        
        return new ArrayList<>(copiaLista.subList(0, n));
    }
}