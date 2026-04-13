/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.torres.proyectociclismo;

import com.torres.proyectociclismo.modelo.CiclistaVelocidad;
import com.torres.proyectociclismo.modelo.CiclistaResistencia;
import com.torres.proyectociclismo.controlador.ControladorCompetidor;
import com.torres.proyectociclismo.vista.VistaCompetidor;

public class ProyectoCiclismo {

    public static void main(String[] args) {

        CiclistaVelocidad c1 = new CiclistaVelocidad("Marcos", 20, "Colombia", 10, 1.70, 65);
        CiclistaResistencia c2 = new CiclistaResistencia("Carlos", 25, "España", 8, 1.75, 68);

        ControladorCompetidor controlador1 = new ControladorCompetidor(c1);
        ControladorCompetidor controlador2 = new ControladorCompetidor(c2);

        VistaCompetidor vista = new VistaCompetidor();

        controlador1.actualizarRanking(2);
        controlador2.actualizarRanking(1);

        vista.mostrar(controlador1.mostrarInfo());
        vista.mostrar(controlador2.mostrarInfo());
    }
}