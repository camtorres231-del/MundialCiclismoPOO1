package com.torres.proyectociclismo.modelo;

import org.junit.Test;
import static org.junit.Assert.*;

public class CompetidorTest {

    @Test
    public void testCalcularPuntosPrimerLugar() {
        CiclistaVelocidad c = new CiclistaVelocidad("Test", 25, "COL", 5, 1.75, 45.5);
        assertEquals(250, c.calcularPuntos(1));
    }

    @Test
    public void testCalcularPuntosSegundoLugar() {
        CiclistaResistencia c = new CiclistaResistencia("Test", 30, "COL", 8, 1.80, 200);
        assertEquals(200, c.calcularPuntos(2));
    }

    @Test
    public void testCalcularPuntosTercerLugar() {
        CiclistaVelocidad c = new CiclistaVelocidad("Test", 25, "COL", 5, 1.75, 45.5);
        assertEquals(150, c.calcularPuntos(3));
    }

    @Test
    public void testCalcularPuntosOtroLugar() {
        CiclistaResistencia c = new CiclistaResistencia("Test", 30, "COL", 8, 1.80, 200);
        assertEquals(50, c.calcularPuntos(5));
    }

    @Test
    public void testActualizarRanking() {
        CiclistaVelocidad c = new CiclistaVelocidad("Test", 25, "COL", 10, 1.75, 45.5);
        c.actualizarRanking(50);
        assertEquals(5, c.getRankingMundial());
    }
}