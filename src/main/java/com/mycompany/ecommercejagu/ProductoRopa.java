/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommercejagu;

/**
 *
 * @author RosmaGUz
 */
// Clase hija - Hereda de Producto
class ProductoRopa extends Producto {
    private String talla;
    private String material;

    public ProductoRopa(String codigo, String nombre, double precio, String talla, String material) {
        super(codigo, nombre, precio); // Llamada al constructor de la clase padre
        this.talla = talla;
        this.material = material;
    }

    // Implementación del método abstracto - Polimorfismo
    @Override
    public String obtenerDetalles() {
        return toString() + " | Talla: " + talla + " | Material: " + material;
    }

    // Getters propios
    public String getTalla() {
        return talla;
    }

    public String getMaterial() {
        return material;
    }
}
