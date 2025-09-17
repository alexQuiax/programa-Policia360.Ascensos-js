//
package com.mycompany.simuladorbalotario.gui;

import com.mycompany.simuladorbalotario.modelo.Balotario;
import com.mycompany.simuladorbalotario.modelo.Pregunta;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VentanaSimulacro extends JDialog {

    private Balotario balotario;
    private String temaSeleccionado;

    public VentanaSimulacro(JFrame parent, String temaSeleccionado, Balotario balotario) {
        super(parent, "Simulacro: " + temaSeleccionado, true);
        this.balotario = balotario;
        this.temaSeleccionado = temaSeleccionado;
        
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setSize(900, 700); // Tamaño aumentado para mejor visualización
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(true);
        
        // Icono de la ventana (opcional)
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/icono.png"));
            setIconImage(icon.getImage());
        } catch (Exception e) {
            // Si no hay icono, continuar sin él
        }
    }

    private void inicializarComponentes() {
        // Panel principal con border layout
        setLayout(new BorderLayout());
        
        // Panel de título
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(240, 240, 240));
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel lblTitulo = new JLabel("Simulacro: " + temaSeleccionado);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(0, 70, 140));
        panelTitulo.add(lblTitulo);
        
        add(panelTitulo, BorderLayout.NORTH);

        // Obtener 20 preguntas aleatorias del tema
        List<Pregunta> preguntasAleatorias = balotario.obtenerPreguntasAleatorias(temaSeleccionado, 20);
        
        if (preguntasAleatorias.isEmpty()) {
            // Mostrar mensaje si no hay preguntas
            JPanel panelMensaje = new JPanel();
            JLabel lblMensaje = new JLabel("No hay preguntas disponibles para el tema: " + temaSeleccionado);
            lblMensaje.setFont(new Font("Arial", Font.PLAIN, 14));
            panelMensaje.add(lblMensaje);
            add(panelMensaje, BorderLayout.CENTER);
        } else {
            // Crear panel de simulacro con scroll
            PanelSimulacro panelSimulacro = new PanelSimulacro(preguntasAleatorias);
            JScrollPane scrollPane = new JScrollPane(panelSimulacro);
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
            
            // Configurar para que el contenido se expanda horizontalmente
            scrollPane.setWheelScrollingEnabled(true);
            scrollPane.getViewport().setScrollMode(JViewport.SIMPLE_SCROLL_MODE);
        
            // Aumentar velocidad del scroll
            scrollPane.getVerticalScrollBar().setUnitIncrement(20);
            scrollPane.getHorizontalScrollBar().setUnitIncrement(20);
            
            add(scrollPane, BorderLayout.CENTER);
            
            // Panel de botones en el sur
            JPanel panelBotones = new JPanel();
            panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
            
            JButton btnCerrar = new JButton("Cerrar Simulacro");
            btnCerrar.addActionListener(_ -> dispose());
            btnCerrar.setFont(new Font("Arial", Font.BOLD, 14));
            btnCerrar.setBackground(new Color(220, 80, 80));
            btnCerrar.setForeground(Color.WHITE);
            
            panelBotones.add(btnCerrar);
            add(panelBotones, BorderLayout.SOUTH);
        }
    }

    // Método estático para mostrar la ventana de forma más simple
    public static void mostrarSimulacro(JFrame parent, String temaSeleccionado, Balotario balotario) {
        VentanaSimulacro ventana = new VentanaSimulacro(parent, temaSeleccionado, balotario);
        ventana.setVisible(true);
    }
}
