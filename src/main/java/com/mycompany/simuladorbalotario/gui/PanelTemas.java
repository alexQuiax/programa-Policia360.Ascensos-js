
package com.mycompany.simuladorbalotario.gui;

import com.mycompany.simuladorbalotario.util.MapeadorTemasArchivos;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Map;

public class PanelTemas extends JPanel {

    public PanelTemas(ActionListener listener) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        // Obtener el mapeo de temas → archivos
        Map<String, String> temasArchivos = MapeadorTemasArchivos.getMapaTemasArchivos();
        
        if (temasArchivos.isEmpty()) {
            // Mensaje si no hay temas configurados
            JLabel lblAdvertencia = new JLabel("No hay temas configurados en el sistema.");
            lblAdvertencia.setAlignmentX(Component.CENTER_ALIGNMENT);
            lblAdvertencia.setForeground(Color.RED);
            add(lblAdvertencia);
            return;
        }

        // Crear botones para cada tema del mapeador
        for (String tema : temasArchivos.keySet()) {
            JButton botonTema = crearBotonTema(tema, listener);
            add(botonTema);
            add(Box.createRigidArea(new Dimension(0, 10))); // espacio vertical entre botones
        }
    }

    private JButton crearBotonTema(String tema, ActionListener listener) {
        JButton botonTema = new JButton(tema);
        
        // Configuración visual del botón
        botonTema.setAlignmentX(Component.CENTER_ALIGNMENT);
        botonTema.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50)); // altura aumentada
        botonTema.setMinimumSize(new Dimension(400, 50)); // ancho mínimo
        botonTema.setPreferredSize(new Dimension(500, 50));
        
        // Estilos visuales mejorados
        botonTema.setFont(new Font("Arial", Font.BOLD, 14));
        botonTema.setBackground(new Color(240, 240, 240));
        botonTema.setForeground(new Color(0, 70, 140));
        botonTema.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        botonTema.setFocusPainted(false);
        
        // Efecto hover
        botonTema.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botonTema.setBackground(new Color(220, 230, 240));
                botonTema.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botonTema.setBackground(new Color(240, 240, 240));
                botonTema.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });

        // Action command y listener
        botonTema.setActionCommand(tema);
        botonTema.addActionListener(listener);
        
        return botonTema;
    }

    /**
     * Método para actualizar el estado de los botones (útil para mostrar temas con/sin preguntas)
     */
    public void actualizarEstadoBotones(Map<String, Boolean> estadosTemas) {
        Component[] componentes = getComponents();
        
        for (Component comp : componentes) {
            if (comp instanceof JButton) {
                JButton boton = (JButton) comp;
                String tema = boton.getActionCommand();
                
                if (estadosTemas.containsKey(tema)) {
                    boolean tienePreguntas = estadosTemas.get(tema);
                    
                    if (tienePreguntas) {
                        boton.setEnabled(true);
                        boton.setToolTipText("Haz clic para ver preguntas de " + tema);
                    } else {
                        boton.setEnabled(false);
                        boton.setBackground(new Color(220, 220, 220));
                        boton.setForeground(Color.GRAY);
                        boton.setToolTipText("No hay preguntas disponibles para " + tema);
                    }
                }
            }
        }
    }

    /**
     * Método para obtener todos los temas mostrados en el panel
     */
    public String[] obtenerTemasDisponibles() {
        Map<String, String> temasArchivos = MapeadorTemasArchivos.getMapaTemasArchivos();
        return temasArchivos.keySet().toArray(new String[0]);
    }
}