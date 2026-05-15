/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ecommercejagu;

/**
 *
 * @author RosmaGUz
 */
 // Clase base - Herencia
abstract class Producto {
    private String codigo;
    private String nombre;
    protected double precio;

    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Polimorfismo: Método abstracto que se implementa de forma distinta en cada clase hija
    public abstract String obtenerDetalles();

    @Override
    public String toString() {
        return "Código: " + codigo + " | Nombre: " + nombre + " | Precio: $" + precio;
    }
}

