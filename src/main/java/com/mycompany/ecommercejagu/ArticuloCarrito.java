/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommercejagu;

/**
 *
 * @author RosmaGUz
 */
class ArticuloCarrito {
    private Producto producto;
    private int cantidad;

    public ArticuloCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // Getters
    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Calcula el subtotal del artículo
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    // Devuelve los datos formateados para mostrar en tablas
    public String[] obtenerDatosParaTabla() {
        return new String[]{
                producto.getCodigo(),
                producto.getNombre(),
                String.format("%.2f", producto.getPrecio()),
                String.valueOf(cantidad),
                String.format("%.2f", getSubtotal())
        };
    }
}

