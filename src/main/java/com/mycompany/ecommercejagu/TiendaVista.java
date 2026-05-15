/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommercejagu;

/**
 *
 * @author RosmaGUz
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// Importa las clases del modelo para poder usarlas en los parámetros (Producto, ArticuloCarrito)
// No es que la vista use directamente el modelo, sino que recibe objetos de esos tipos.
// Es importante que estos importes estén si tus archivos están en un paquete.
// Si están en el mismo directorio sin paquete, no necesitarías los imports explícitos.
// Para este ejemplo, asumimos que están en el mismo directorio.
// import com.yourpackage.model.Producto; // Si usas paquetes
// import com.yourpackage.model.ArticuloCarrito; // Si usas paquetes

class TiendaVista extends JFrame {

    private static final long serialVersionUID = 1L;
    private TiendaControlador controlador; // El controlador se inyecta aquí

    // Componentes de la interfaz (igual que antes)
    private JTable tablaProductos;
    private JTable tablaCarrito;
    private DefaultTableModel modeloTablaProductos;
    private DefaultTableModel modeloTablaCarrito;
    private JTextField txtCodigo;
    private JTextField txtCantidad;
    private JLabel lblTotal;

    public TiendaVista() {
        // Configuración de la ventana (igual que antes)
        setTitle("Tienda Virtual");
        setSize(850, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JTabbedPane pestañas = new JTabbedPane();

        // Pestaña: Productos
        JPanel panelProductos = new JPanel(new BorderLayout());
        String[] columnasProductos = {"Código", "Nombre", "Precio ($)", "Detalles"};
        modeloTablaProductos = new DefaultTableModel(columnasProductos, 0);
        tablaProductos = new JTable(modeloTablaProductos);
        panelProductos.add(new JScrollPane(tablaProductos), BorderLayout.CENTER);
        pestañas.addTab("Productos", panelProductos);

        // Pestaña: Carrito de compras
        JPanel panelCompras = new JPanel(new BorderLayout());

        // Panel de entrada de datos
        JPanel panelEntrada = new JPanel(new FlowLayout());
        panelEntrada.add(new JLabel("Código Producto:"));
        txtCodigo = new JTextField(10);
        panelEntrada.add(txtCodigo);

        panelEntrada.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField(5);
        panelEntrada.add(txtCantidad);

        JButton btnAgregar = new JButton("Agregar al Carrito");
        panelEntrada.add(btnAgregar);
        panelCompras.add(panelEntrada, BorderLayout.NORTH);

        // Tabla del carrito
        String[] columnasCarrito = {"Código", "Nombre", "Precio ($)", "Cantidad", "Subtotal ($)"};
        modeloTablaCarrito = new DefaultTableModel(columnasCarrito, 0);
        tablaCarrito = new JTable(modeloTablaCarrito);
        panelCompras.add(new JScrollPane(tablaCarrito), BorderLayout.CENTER);

        // Panel inferior: Total y botones
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        lblTotal = new JLabel("Total a pagar: $0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 14));
        panelInferior.add(lblTotal);

        JButton btnFinalizar = new JButton("Finalizar Compra");
        panelInferior.add(btnFinalizar);
        panelCompras.add(panelInferior, BorderLayout.SOUTH);

        add(pestañas);

        // AHORA LOS LISTENERS LLAMAN AL CONTROLADOR
        // Se asegura que 'controlador' no sea null antes de añadir el listener
        // (Aunque en el main se asegura de que se setea antes de hacer visible la vista)
        btnAgregar.addActionListener(e -> {
            if (controlador != null) {
                controlador.agregarProductoAlCarrito();
            }
        });
        btnFinalizar.addActionListener(e -> {
            if (controlador != null) {
                controlador.finalizarCompra();
            }
        });
    }

    // Métodos para actualizar la vista, recibiendo datos del controlador
    public void mostrarProductos(List<Producto> productos) {
        modeloTablaProductos.setRowCount(0); // Limpia la tabla antes de agregar nuevos datos
        if (productos != null) {
            for (Producto p : productos) {
                modeloTablaProductos.addRow(new Object[]{
                        p.getCodigo(),
                        p.getNombre(),
                        String.format("%.2f", p.getPrecio()),
                        p.obtenerDetalles()
                });
            }
        }
    }

    public void mostrarCarrito(List<ArticuloCarrito> carrito) {
        modeloTablaCarrito.setRowCount(0); // Limpia la tabla
        if (carrito != null) {
            for (ArticuloCarrito art : carrito) {
                modeloTablaCarrito.addRow(art.obtenerDatosParaTabla());
            }
        }
    }

    public void actualizarTotal(double total) {
        lblTotal.setText(String.format("Total a pagar: $%.2f", total));
    }

    // Obtener datos del usuario (inputs)
    public String obtenerCodigoIngresado() {
        return txtCodigo.getText().trim();
    }

    public int obtenerCantidadIngresada() {
        try {
            return Integer.parseInt(txtCantidad.getText().trim());
        } catch (NumberFormatException e) {
            return 0; // Retorna 0 o lanza una excepción para que el controlador la maneje
        }
    }

    public void limpiarCampos() {
        txtCodigo.setText("");
        txtCantidad.setText("");
    }

    public void mostrarMensaje(String mensaje, String titulo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    // Método para que el Controlador pueda "inyectarse" en la Vista
    public void setControlador(TiendaControlador controlador) {
        this.controlador = controlador;
    }
}



