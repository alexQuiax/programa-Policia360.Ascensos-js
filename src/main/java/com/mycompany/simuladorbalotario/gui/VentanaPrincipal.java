//
package com.mycompany.simuladorbalotario.gui;

import com.mycompany.simuladorbalotario.modelo.Balotario;
import com.mycompany.simuladorbalotario.modelo.Pregunta;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VentanaPrincipal extends JFrame {

    private Balotario balotario;
    private JPanel panelCentral;
    private CardLayout cardLayout;
    private String temaSeleccionadoActual;
    private PanelTemas panelTemas;
    private JScrollPane scrollPaneCentral;

    public VentanaPrincipal() {
        
        // Configuración básica de la ventana primero
        setTitle("Ascenso PNP - Simulador de Examen");
        setSize(800, 700);
        setMinimumSize(new Dimension(600, 500)); // Tamaño mínimo para redimensionar
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Inicializar el balotario
        balotario = new Balotario();

        // Panel de bienvenida
        JPanel panelBienvenida = crearPanelBienvenida();
        add(panelBienvenida, BorderLayout.NORTH);

        // Panel central con CardLayout para cambiar vistas dentro del scroll
        cardLayout = new CardLayout();
        panelCentral = new JPanel(cardLayout);
        panelCentral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Crear JScrollPane para el panel central
        scrollPaneCentral = new JScrollPane(panelCentral);
        scrollPaneCentral.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPaneCentral.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPaneCentral.getVerticalScrollBar().setUnitIncrement(16); // Scroll más suave
        scrollPaneCentral.setBorder(BorderFactory.createEmptyBorder());

        add(scrollPaneCentral, BorderLayout.CENTER);

        // Crear y agregar el panel de temas
        panelTemas = new PanelTemas(new ManejadorBotonesTema());
        
        // Añadir listener de rueda del mouse al panelTemas para redirigir el scroll al scrollPaneCentral
        panelTemas.addMouseWheelListener(e -> {
            scrollPaneCentral.dispatchEvent(SwingUtilities.convertMouseEvent(panelTemas, e, scrollPaneCentral));
        });
        
        panelCentral.add(crearScrollPanel(panelTemas), "TEMAS");

        // Panel inferior con botones
        add(crearPanelBotones(), BorderLayout.SOUTH);

        // Actualizar estado de botones
        actualizarEstadoBotonesTemas();
    }

    private JPanel crearPanelBienvenida() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(new Color(240, 240, 240));

        JLabel lblmarca = new JLabel("Policía360.Ascensos");
        lblmarca.setFont(new Font("Arial", Font.BOLD, 24));
        lblmarca.setForeground(new Color(0, 10, 140));
        lblmarca.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblTitulo = new JLabel("SIMULADOR DE EXAMEN DE CONOCIMIENTOS");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(0, 70, 140));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblInstrucciones = new JLabel("Seleccione un tema para comenzar");
        lblInstrucciones.setFont(new Font("Arial", Font.PLAIN, 14));
        lblInstrucciones.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(lblmarca);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(lblTitulo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(lblInstrucciones);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panel.setBackground(new Color(240, 240, 240));

        JButton btnVolver = new JButton("Volver a Temas");
        btnVolver.addActionListener(_ -> mostrarPanelTemas());
        btnVolver.setFont(new Font("Arial", Font.BOLD, 12));
        btnVolver.setPreferredSize(new Dimension(150, 35));

        panel.add(btnVolver);
        return panel;
    }

    private JScrollPane crearScrollPanel(JPanel panel) {
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.getHorizontalScrollBar().setUnitIncrement(16);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        return scrollPane;
    }

    private class ManejadorBotonesTema implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            temaSeleccionadoActual = e.getActionCommand();
            System.out.println("Tema seleccionado: " + temaSeleccionadoActual);
            mostrarOpcionesTema();
        }
    }

    private void mostrarOpcionesTema() {
        JPanel panelContenedor = new JPanel(new BorderLayout());
        panelContenedor.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        JPanel panelOpciones = new JPanel();
        panelOpciones.setLayout(new BoxLayout(panelOpciones, BoxLayout.Y_AXIS));
        panelOpciones.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTitulo = new JLabel("Tema: " + temaSeleccionadoActual);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(0, 70, 140));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JButton btnSimulacro = new JButton("Iniciar Simulacro (20 preguntas)");
        JButton btnVerTodas = new JButton("Ver Todas las Preguntas");

        configurarBotonOpcion(btnSimulacro, new Color(0, 120, 215));
        configurarBotonOpcion(btnVerTodas, new Color(80, 180, 80));

        btnSimulacro.addActionListener(_ -> iniciarSimulacro());
        btnVerTodas.addActionListener(_ -> verTodasLasPreguntas());

        panelOpciones.add(lblTitulo);
        panelOpciones.add(btnSimulacro);
        panelOpciones.add(Box.createRigidArea(new Dimension(0, 20)));
        panelOpciones.add(btnVerTodas);

        panelContenedor.add(panelOpciones, BorderLayout.CENTER);
        panelCentral.add(crearScrollPanel(panelContenedor), "OPCIONES");
        cardLayout.show(panelCentral, "OPCIONES");
        
        // Scroll al inicio
        SwingUtilities.invokeLater(() -> {
            scrollPaneCentral.getVerticalScrollBar().setValue(0);
        });
    }

    private void configurarBotonOpcion(JButton boton, Color color) {
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setMaximumSize(new Dimension(300, 50));
        boton.setPreferredSize(new Dimension(300, 50));
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                boton.setBackground(color.darker());
                boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                boton.setBackground(color);
                boton.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        });
    }

    private void iniciarSimulacro() {
        VentanaSimulacro.mostrarSimulacro(this, temaSeleccionadoActual, balotario);
    }

    private void verTodasLasPreguntas() {
        List<Pregunta> preguntas = balotario.obtenerPreguntasPorTema(temaSeleccionadoActual);
        
        JDialog dialog = new JDialog(this, "Preguntas: " + temaSeleccionadoActual, true);
        dialog.setSize(900, 700);
        dialog.setMinimumSize(new Dimension(700, 500));
        dialog.setLocationRelativeTo(this);
        
        PanelListaPreguntas panelPreguntas = new PanelListaPreguntas(preguntas);
        JScrollPane scrollPane = new JScrollPane(panelPreguntas);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }

    private void mostrarPanelTemas() {
        cardLayout.show(panelCentral, "TEMAS");
        actualizarEstadoBotonesTemas();
        
        // Scroll al inicio al volver a temas
        SwingUtilities.invokeLater(() -> {
            scrollPaneCentral.getVerticalScrollBar().setValue(0);
        });
    }

    private void actualizarEstadoBotonesTemas() {
        Map<String, Boolean> estadosTemas = new HashMap<>();
        String[] temas = panelTemas.obtenerTemasDisponibles();
        
        for (String tema : temas) {
            boolean tienePreguntas = balotario.tienePreguntas(tema);
            estadosTemas.put(tema, tienePreguntas);
        }
        
        panelTemas.actualizarEstadoBotones(estadosTemas);
    }

}