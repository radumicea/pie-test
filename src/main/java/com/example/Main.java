package com.example;

public class Main {
    public static void Main() throws PreaMulteRoti {
        Roata r1 = new Roata(5);
        Roata r2 = new Roata(6);
        Roata r3 = new Roata(7);
        Roata r4 = new Roata(8);
        Masina m = new Masina("VW");
        m.adaugaRoata(r1);
        m.adaugaRoata(r2);
        m.adaugaRoata(r3);
        m.adaugaRoata(r4);
        System.out.println(m.calculeazaArieTotala());
    }
}