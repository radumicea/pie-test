package com.example;

public class Roata {
    private double raza;

    public Roata(double raza) {
        this.raza = raza;
    }

    public double calculeazaArie() {
        return Math.PI * this.raza * this.raza;
    }
}