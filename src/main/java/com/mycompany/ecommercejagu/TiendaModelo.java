/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommercejagu;

/**
 *
 * @author RosmaGUz
 */
import java.util.ArrayList;
import java.util.List;

class TiendaModelo {
    private List<Producto> productosDisponibles;
    private List<ArticuloCarrito> carrito;

    public TiendaModelo() {
        productosDisponibles = new ArrayList<>();
        carrito = new ArrayList<>();
        cargarProductosEjemplo();
    }

    // Carga productos de prueba
    private void cargarProductosEjemplo() {
        productosDisponibles.add(new ProductoRopa("P001", "Camiseta Algodón", 15.99, "M", "Algodón"));
        productosDisponibles.add(new ProductoRopa("P002", "Pantalón Mezclilla", 25.50, "L", "Mezclilla"));
        productosDisponibles.add(new ProductoRopa("P003", "Chaqueta Lana", 35.20, "S", "Lana"));
        productosDisponibles.add(new ProductoAccesorio("A001", "Gorra Básica", 8.75, "Tela", true));
        productosDisponibles.add(new ProductoAccesorio("A002", "Reloj Casual", 45.99, "Acero", false));
    }

    // Obtener lista de productos
    public List<Producto> obtenerProductos() {
        return productosDisponibles;
    }

    // Buscar producto por código
    public Producto buscarProductoPorCodigo(String codigo) {
        for (Producto p : productosDisponibles) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    // Agregar producto al carrito
    public boolean agregarAlCarrito(Producto producto, int cantidad) {
        if (producto != null && cantidad > 0) {
            carrito.add(new ArticuloCarrito(producto, cantidad));
            return true;
        }
        return false;
    }

    // Obtener contenido del carrito
    public List<ArticuloCarrito> obtenerCarrito() {
        return carrito;
    }

    // Calcular total de la compra
    public double calcularTotal() {
        double total = 0;
        for (ArticuloCarrito articulo : carrito) {
            total += articulo.getSubtotal();
        }
        return total;
    }

    // Vaciar carrito
    public void limpiarCarrito() {
        carrito.clear();
    }
}
