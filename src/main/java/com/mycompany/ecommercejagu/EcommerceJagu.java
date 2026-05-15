/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ecommercejagu;

/**
 *
 * @author RosmaGUz
 */
import javax.swing.SwingUtilities;

public class EcommerceJagu {
    public static void main(String[] args) {
        // Ejecutar la interfaz gráfica en el hilo correcto de Swing
        SwingUtilities.invokeLater(() -> {
            TiendaModelo modelo = new TiendaModelo();
            TiendaVista vista = new TiendaVista();
            TiendaControlador controlador = new TiendaControlador(modelo, vista);

            controlador.iniciarAplicacion();
            controlador.agregarProductoAlCarrito();
            vista.setVisible(true);
        });
    }
}

