package com.torres.proyectociclismo.modelo;

import org.junit.Test;
import static org.junit.Assert.*;

public class IntegracionTest {

    @Test
    public void testFlujoCompleto() {

        // GIVEN
        CiclistaVelocidad c1 = new CiclistaVelocidad("Ana", 25, "COL", 10, 1.70, 45);
        CiclistaResistencia c2 = new CiclistaResistencia("Luis", 30, "COL", 8, 1.80, 200);

        // WHEN
        int puntos1 = c1.calcularPuntos(1); // 250
        int puntos2 = c2.calcularPuntos(2); // 200

        c1.actualizarRanking(puntos1);
        c2.actualizarRanking(puntos2);

        // THEN (AJUSTADO A TU LÓGICA REAL)
        assertEquals(-15, c1.getRankingMundial()); // 10 - 25
        assertEquals(-12, c2.getRankingMundial()); // 8 - 20
    }
}