
package com.mycompany.simuladorbalotario.util;

import com.mycompany.simuladorbalotario.modelo.Pregunta;
import com.mycompany.simuladorbalotario.modelo.Alternativa;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CargadorPreguntas {

    public List<Pregunta> cargarPreguntasDesdeCSV(String nombreArchivo) {
        List<Pregunta> preguntas = new ArrayList<>();

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(nombreArchivo);
             BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            String linea;
            boolean primeraLinea = true; // Para saltar el encabezado

            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                Pregunta pregunta = parsearLineaCSV(linea);
                if (pregunta != null) {
                    preguntas.add(pregunta);
                }
            }

        } catch (IOException e) {
            System.err.println("Error al cargar el archivo CSV: " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("Archivo no encontrado: " + nombreArchivo);
        }

        return preguntas;
    }

    private Pregunta parsearLineaCSV(String linea) {
        try {
            String[] campos = linea.split(";", -1); // -1 para incluir campos vacíos

            int id = Integer.parseInt(campos[0].trim());
            String tema = campos[1].trim();
            String enunciado = campos[2].trim();

            // Crear alternativas (columnas 3 a 7)
            List<Alternativa> alternativas = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                String textoAlternativa = campos[3 + i].trim();
                alternativas.add(new Alternativa(i + 1, textoAlternativa));
            }

            // Convertir "Opción X" a int (ej: "Opción 2" -> 2)
            String respuestaStr = campos[8].trim();
            int respuestaCorrecta = Integer.parseInt(respuestaStr.replace("Opción ", ""));

            String ubicacion = campos[9].trim();
            int codigo = Integer.parseInt(campos[10].trim());

            return new Pregunta(id, tema, enunciado, alternativas, respuestaCorrecta, ubicacion, codigo);

        } catch (Exception e) {
            System.err.println("Error al parsear línea: " + linea + " - " + e.getMessage());
            return null;
        }
    }
}
