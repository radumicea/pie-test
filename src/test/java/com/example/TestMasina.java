package com.example;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class TestMasina 
{
    /**
     * Rigorous Test :-)
     */

    @Test(expected = PreaMulteRoti.class)
    public void checkRotiAdded() throws PreaMulteRoti
    {
        Masina m = new Masina("VW");
        m.adaugaRoata(new Roata(4));
        m.adaugaRoata(new Roata(3));
        m.adaugaRoata(new Roata(2));
        m.adaugaRoata(new Roata(1));
        m.adaugaRoata(new Roata(0));
    }
    
    @Test
    public void checkTotalArea() throws PreaMulteRoti
    {
        Masina m = new Masina("VW");
        m.adaugaRoata(new Roata(4));
        m.adaugaRoata(new Roata(3));
        m.adaugaRoata(new Roata(2));
        m.adaugaRoata(new Roata(1));
        assertTrue(m.calculeazaArieTotala() == 94.2);
    }
}
