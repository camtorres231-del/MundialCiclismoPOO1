/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.torres.proyectociclismo.modelo;

public class CiclistaVelocidad extends Competidor {

    public CiclistaVelocidad(String nombre, int edad, String pais, int ranking, double estatura, double peso) {
        super(nombre, edad, pais, ranking, estatura, peso);
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Velocidad";
    }

    // Método normal
    public void entrenar() {
        System.out.println("Entrenamiento básico");
    }

    // Método sobrecargado
    public void entrenar(int horas) {
        if (horas > 5) {
            System.out.println("Entrenamiento intensivo");
        } else {
            System.out.println("Entrenamiento moderado");
        }
    }
}