/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.torres.proyectociclismo.modelo;

public class CiclistaResistencia extends Competidor {

    public CiclistaResistencia(String nombre, int edad, String pais, int ranking, double estatura, double peso) {
        super(nombre, edad, pais, ranking, estatura, peso);
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: Resistencia";
    }
}