
package com.mycompany.simuladorbalotario.gui;

import com.mycompany.simuladorbalotario.modelo.Pregunta;
import com.mycompany.simuladorbalotario.modelo.Alternativa;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PanelListaPreguntas extends JPanel {

    public PanelListaPreguntas(List<Pregunta> preguntas) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        if (preguntas.isEmpty()) {
            JLabel lblNoPreguntas = new JLabel("No hay preguntas para este tema.");
            lblNoPreguntas.setAlignmentX(Component.CENTER_ALIGNMENT);
            add(lblNoPreguntas);
            return;
        }

        for (int i = 0; i < preguntas.size(); i++) {
            Pregunta pregunta = preguntas.get(i);
            add(crearPanelPregunta(pregunta, i + 1));
            add(Box.createRigidArea(new Dimension(0, 25))); // Espacio entre preguntas
        }
    }

    private JPanel crearPanelPregunta(Pregunta pregunta, int numero) {
        JPanel panelPregunta = new JPanel();
        panelPregunta.setLayout(new BoxLayout(panelPregunta, BoxLayout.Y_AXIS));
        panelPregunta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panelPregunta.setBackground(Color.WHITE);
        panelPregunta.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelPregunta.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        // Número y enunciado de la pregunta
        JLabel lblNumero = new JLabel(numero + ". (Preg. N°" + pregunta.getId() + ") " + pregunta.getEnunciado());
        lblNumero.setFont(new Font("Arial", Font.BOLD, 14));
        lblNumero.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblNumero.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        panelPregunta.add(lblNumero);

        panelPregunta.add(Box.createRigidArea(new Dimension(0, 10)));

        // Alternativa correcta
        Alternativa correcta = obtenerAlternativaCorrecta(pregunta);
        if (correcta != null) {
            JLabel lblCorrecta = new JLabel("✓ Correcta: Opción " + correcta.getNumero() + ". " + correcta.getTexto());
            lblCorrecta.setFont(new Font("Arial", Font.PLAIN, 13));
            lblCorrecta.setForeground(new Color(0, 128, 0)); // Verde oscuro
            lblCorrecta.setAlignmentX(Component.LEFT_ALIGNMENT);
            lblCorrecta.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
            panelPregunta.add(lblCorrecta);
        }

        // Referencia legal (ubicación)
        if (pregunta.getUbicacion() != null && !pregunta.getUbicacion().isEmpty()) {
            panelPregunta.add(Box.createRigidArea(new Dimension(0, 5)));
            
            JLabel lblUbicacion = new JLabel("📖 Referencia: " + pregunta.getUbicacion());
            lblUbicacion.setFont(new Font("Arial", Font.ITALIC, 12));
            lblUbicacion.setForeground(Color.GRAY);
            lblUbicacion.setAlignmentX(Component.LEFT_ALIGNMENT);
            lblUbicacion.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
            panelPregunta.add(lblUbicacion);
        }

        return panelPregunta;
    }

    private Alternativa obtenerAlternativaCorrecta(Pregunta pregunta) {
        for (Alternativa alternativa : pregunta.getAlternativas()) {
            if (alternativa.getNumero() == pregunta.getRespuestaCorrecta()) {
                return alternativa;
            }
        }
        return null;
    }
}

