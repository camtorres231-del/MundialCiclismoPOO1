package com.torres.proyectociclismo.modelo;

public class Competidor {
    protected String nombre;
    protected int edad;
    protected String pais;
    protected int ranking;
    protected double estatura;
    protected double peso;

    public Competidor(String nombre, int edad, String pais, int ranking, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.ranking = ranking;
        this.estatura = estatura;
        this.peso = peso;
    }

    public int calcularPuntos(int posicion) {
        switch (posicion) {
            case 1: return 250;
            case 2: return 200;
            case 3: return 150;
            default: return 50;
        }
    }

    public void actualizarRanking(int puntos) {
        ranking = ranking - (puntos / 10);
    }

    public int getRankingMundial() {
        return ranking;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Ranking: " + ranking;
    }
}