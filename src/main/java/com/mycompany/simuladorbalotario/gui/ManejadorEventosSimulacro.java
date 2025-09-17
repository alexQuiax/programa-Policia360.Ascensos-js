
package com.mycompany.simuladorbalotario.gui;

import com.mycompany.simuladorbalotario.modelo.Pregunta;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ManejadorEventosSimulacro implements ActionListener {
    private PanelSimulacro panelSimulacro;
    private Pregunta preguntaActual;
    private JRadioButton[] botonesOpciones;
    private Timer timerFeedback;

    public ManejadorEventosSimulacro(PanelSimulacro panelSimulacro, Pregunta preguntaActual, 
                                   JRadioButton[] botonesOpciones) {
        this.panelSimulacro = panelSimulacro;
        this.preguntaActual = preguntaActual;
        this.botonesOpciones = botonesOpciones;
        this.timerFeedback = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reiniciarColoresBotones();
            }
        });
        timerFeedback.setRepeats(false); // Ejecutar solo una vez
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JRadioButton botonSeleccionado = (JRadioButton) e.getSource();
        int numeroAlternativa = obtenerNumeroAlternativa(botonSeleccionado);

        if (numeroAlternativa != -1) {
            verificarRespuesta(numeroAlternativa, botonSeleccionado);
        }
    }

    private int obtenerNumeroAlternativa(JRadioButton boton) {
        for (int i = 0; i < botonesOpciones.length; i++) {
            if (boton == botonesOpciones[i]) {
                return i + 1; // Los números de alternativa van de 1 a 5
            }
        }
        return -1;
    }

    private void verificarRespuesta(int numeroAlternativa, JRadioButton botonSeleccionado) {
        // Deshabilitar todos los botones para evitar múltiples selecciones
        for (JRadioButton boton : botonesOpciones) {
            boton.setEnabled(false);
        }

        if (preguntaActual.getRespuestaCorrecta() == numeroAlternativa) {
            // Respuesta correcta
            botonSeleccionado.setBackground(new Color(200, 255, 200)); // Verde claro
            botonSeleccionado.setOpaque(true);
            mostrarRespuestaCorrectaCompleta();
        } else {
            // Respuesta incorrecta
            botonSeleccionado.setBackground(new Color(255, 200, 200)); // Rojo claro
            botonSeleccionado.setOpaque(true);
            resaltarRespuestaCorrecta();
            timerFeedback.start(); // Iniciar temporizador para reiniciar colores
        }
    }

    private void resaltarRespuestaCorrecta() {
        int numeroCorrecto = preguntaActual.getRespuestaCorrecta();
        if (numeroCorrecto >= 1 && numeroCorrecto <= botonesOpciones.length) {
            JRadioButton botonCorrecto = botonesOpciones[numeroCorrecto - 1];
            botonCorrecto.setBackground(new Color(200, 255, 200)); // Verde claro
            botonCorrecto.setOpaque(true);
        }
    }

    private void mostrarRespuestaCorrectaCompleta() {
        // Mostrar panel con la respuesta correcta completa
        panelSimulacro.mostrarFeedbackCorrecto(preguntaActual);
    }

    private void reiniciarColoresBotones() {
        for (JRadioButton boton : botonesOpciones) {
            boton.setBackground(UIManager.getColor("RadioButton.background"));
            boton.setOpaque(false);
            boton.setEnabled(true);
        }
        
        // Limpiar selección
        ButtonGroup grupo = new ButtonGroup();
        for (JRadioButton boton : botonesOpciones) {
            grupo.add(boton);
        }
        grupo.clearSelection();
        
        // Ocultar feedback si está visible
        panelSimulacro.ocultarFeedback();
    }

    public void detenerTimer() {
        if (timerFeedback.isRunning()) {
            timerFeedback.stop();
        }
    }
}

