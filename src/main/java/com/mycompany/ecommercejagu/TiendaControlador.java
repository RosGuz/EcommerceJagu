/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommercejagu;

/**
 *
 * @author RosmaGUz
 */
class TiendaControlador {
    private TiendaModelo modelo;
    private TiendaVista vista;

    public TiendaControlador(TiendaModelo modelo, TiendaVista vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setControlador(this); // Aquí se inyecta el controlador en la vista
    }

    // Iniciar la aplicación y cargar datos iniciales
    public void iniciarAplicacion() {
        // El controlador pide al modelo los productos y se los pasa a la vista
        vista.mostrarProductos(modelo.obtenerProductos());
        // El controlador pide al modelo el carrito y se lo pasa a la vista
        vista.mostrarCarrito(modelo.obtenerCarrito()); // Mostrar el carrito inicial (vacío)
        vista.actualizarTotal(modelo.calcularTotal());
    }

    // Acción: Agregar producto al carrito (llamada por la vista)
    public void agregarProductoAlCarrito() {
        String codigo = vista.obtenerCodigoIngresado();
        int cantidad = vista.obtenerCantidadIngresada();

        // Validaciones en el controlador (o delegarlas al modelo)
        if (codigo.isEmpty()) {
            vista.mostrarMensaje("Ingresa un código de producto válido", "Error");
            return;
        }
        if (cantidad <= 0) {
            vista.mostrarMensaje("Ingresa una cantidad mayor a cero", "Error");
            return;
        }

        // El controlador busca el producto en el modelo
        Producto producto = modelo.buscarProductoPorCodigo(codigo);
        // El controlador le dice al modelo que agregue el producto
        boolean agregado = modelo.agregarAlCarrito(producto, cantidad);

        if (agregado) {
            // Si se agregó, el controlador pide el carrito actualizado al modelo
            // y se lo pasa a la vista para que lo muestre
            vista.mostrarCarrito(modelo.obtenerCarrito());
            vista.actualizarTotal(modelo.calcularTotal());
            vista.limpiarCampos();
            vista.mostrarMensaje("Producto agregado correctamente", "Éxito");
        } else {
            vista.mostrarMensaje("No se encontró el producto o datos inválidos", "Error");
        }
    }

    // Acción: Finalizar compra (llamada por la vista)
    public void finalizarCompra() {
        if (modelo.obtenerCarrito().isEmpty()) {
            vista.mostrarMensaje("El carrito está vacío", "Información");
            return;
        }

        double total = modelo.calcularTotal();
        vista.mostrarMensaje("Compra finalizada con éxito!\nTotal a pagar: $" + String.format("%.2f", total), "Compra Exitosa");

        // El controlador le dice al modelo que limpie el carrito
        modelo.limpiarCarrito();
        // El controlador pide el carrito vacío al modelo y se lo pasa a la vista
        vista.mostrarCarrito(modelo.obtenerCarrito());
        vista.actualizarTotal(0); // El total ahora es 0
    }
}
