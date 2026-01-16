package com.example;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class TestRoata 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void checkArea()
    {
        Roata r = new Roata(5);
        assertTrue(r.calculeazaArie() == 78.5);
    }
}
