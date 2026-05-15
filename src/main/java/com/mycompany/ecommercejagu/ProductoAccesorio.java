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
class ProductoAccesorio extends Producto {
    private String tipoMaterial;
    private boolean esPersonalizable;

    public ProductoAccesorio(String codigo, String nombre, double precio, String tipoMaterial, boolean esPersonalizable) {
        super(codigo, nombre, precio); // Llamada al constructor de la clase padre
        this.tipoMaterial = tipoMaterial;
        this.esPersonalizable = esPersonalizable;
    }

    // Implementación del método abstracto - Polimorfismo
    @Override
    public String obtenerDetalles() {
        return toString() + " | Material: " + tipoMaterial + " | Personalizable: " + (esPersonalizable ? "Sí" : "No");
    }

    // Getters propios
    public String getTipoMaterial() {
        return tipoMaterial;
    }

    public boolean isEsPersonalizable() {
        return esPersonalizable;
    }
}

