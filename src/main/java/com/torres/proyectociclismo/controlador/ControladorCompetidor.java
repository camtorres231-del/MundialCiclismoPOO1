/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.torres.proyectociclismo.controlador;

import com.torres.proyectociclismo.modelo.Competidor;

public class ControladorCompetidor {

    private final Competidor Competidor;

    public ControladorCompetidor(Competidor competidor) {
        this.Competidor = competidor;
    }

    public void actualizarRanking(int puntos) {
        Competidor.actualizarRanking(puntos);
    }

    public String mostrarInfo() {
        return Competidor.toString();
    }
}