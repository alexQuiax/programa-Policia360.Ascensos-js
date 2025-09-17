
package com.mycompany.simuladorbalotario;

import com.mycompany.simuladorbalotario.gui.VentanaPrincipal;
import javax.swing.SwingUtilities;

public class SimuladorBalotario {

    public static void main(String[] args) {
        // Asegurar que la GUI se ejecute en el hilo correcto
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
//