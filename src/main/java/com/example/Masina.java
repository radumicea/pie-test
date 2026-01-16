package com.example;

import java.util.*;

public class Masina {
    private String marca;
    private Collection<Roata> roti;

    public Masina(String marca) {
        this.marca = marca;
        this.roti = new ArrayList<Roata>(4);
    }

    public void adaugaRoata(Roata roata) throws PreaMulteRoti {
        if (this.roti.size() == 4) {
            throw new PreaMulteRoti();
        }
        this.roti.add(roata);
    }

    public double calculeazaArieTotala() {
        double suma = 0;
        for (Roata roata : this.roti) {
            suma += roata.calculeazaArie();
        }
        return suma;
    }
}