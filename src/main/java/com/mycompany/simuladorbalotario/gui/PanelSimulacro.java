
package com.mycompany.simuladorbalotario.gui;

import com.mycompany.simuladorbalotario.modelo.Pregunta;
import com.mycompany.simuladorbalotario.modelo.Alternativa;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PanelSimulacro extends JPanel {

    private List<Pregunta> preguntas;

    public PanelSimulacro(List<Pregunta> preguntas) {
        this.preguntas = preguntas;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        if (preguntas == null || preguntas.isEmpty()) {
            JLabel lblNoPreguntas = new JLabel("No hay preguntas para el simulacro.");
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
        JLabel lblNumero = new JLabel(numero + ".- (Preg. N°" + pregunta.getId() + ") " + pregunta.getEnunciado());
        lblNumero.setFont(new Font("Arial", Font.BOLD, 14));
        lblNumero.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        lblNumero.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        
        // MODIFICACIÓN: Configurar para que el texto largo se ajuste en múltiples líneas
        lblNumero.setVerticalTextPosition(SwingConstants.TOP);
        lblNumero.setHorizontalTextPosition(SwingConstants.LEFT);
        
        panelPregunta.add(lblNumero);
        panelPregunta.add(Box.createRigidArea(new Dimension(0, 10)));

        // Crear radio buttons para las alternativas
        JRadioButton[] botonesOpciones = new JRadioButton[pregunta.getAlternativas().size()];
        ButtonGroup grupo = new ButtonGroup();

        for (int i = 0; i < pregunta.getAlternativas().size(); i++) {
            Alternativa alternativa = pregunta.getAlternativas().get(i);
            JRadioButton boton = new JRadioButton(alternativa.getNumero() + ". " + alternativa.getTexto());
            boton.setActionCommand(String.valueOf(alternativa.getNumero()));
            boton.setAlignmentX(Component.LEFT_ALIGNMENT);
            
            boton.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
            
            botonesOpciones[i] = boton;
            grupo.add(boton);
            panelPregunta.add(boton);

            // Agregar manejador de eventos
            ManejadorEventosSimulacro manejador = 
                new ManejadorEventosSimulacro(this, pregunta, botonesOpciones);
            boton.addActionListener(manejador);
        }

        return panelPregunta;
    }

    // Método para mostrar feedback cuando la respuesta es correcta
    public void mostrarFeedbackCorrecto(Pregunta pregunta) {
        // Crear panel de feedback
        JPanel panelFeedback = new JPanel();
        panelFeedback.setLayout(new BoxLayout(panelFeedback, BoxLayout.Y_AXIS));
        panelFeedback.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        panelFeedback.setBackground(new Color(230, 255, 230));
        
        // Encontrar la alternativa correcta
        Alternativa correcta = null;
        for (Alternativa alt : pregunta.getAlternativas()) {
            if (alt.getNumero() == pregunta.getRespuestaCorrecta()) {
                correcta = alt;
                break;
            }
        }
        
        if (correcta != null) {
            JLabel lblFeedback = new JLabel("✅ Correcto! Respuesta: Opción " + 
                correcta.getNumero() + ". " + correcta.getTexto());
            lblFeedback.setFont(new Font("Arial", Font.BOLD, 13));
            panelFeedback.add(lblFeedback);
        }
        
        // Agregar espacio y referencia legal si existe
        panelFeedback.add(Box.createRigidArea(new Dimension(0, 5)));
        
        if (pregunta.getUbicacion() != null && !pregunta.getUbicacion().isEmpty()) {
            JLabel lblReferencia = new JLabel("📖 Referencia: " + pregunta.getUbicacion());
            lblReferencia.setFont(new Font("Arial", Font.ITALIC, 12));
            lblReferencia.setForeground(Color.DARK_GRAY);
            panelFeedback.add(lblReferencia);
        }
        
        // Agregar el feedback al panel principal
        add(panelFeedback);
        revalidate();
        repaint();
    }

    // Método para ocultar el feedback
    public void ocultarFeedback() {
        // Buscar y remover cualquier panel de feedback existente
        Component[] componentes = getComponents();
        for (Component comp : componentes) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                if (panel.getBackground().equals(new Color(230, 255, 230))) {
                    remove(panel);
                    break;
                }
            }
        }
        revalidate();
        repaint();
    }

    public List<Pregunta> getPreguntas() {
        return preguntas;
    }
}