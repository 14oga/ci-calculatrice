package com.dclic.calculatrice;

/**
 * Calculatrice simple utilisee pour illustrer l'Integration Continue avec Jenkins.
 */
public class Calculatrice {

    public int additionner(int a, int b) {
        return a + b;
    }

    public int soustraire(int a, int b) {
        return a - b;
    }

    public int multiplier(int a, int b) {
        return a * b;
    }

    public double diviser(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zero impossible");
        }
        return (double) a / b;
    }

    public boolean estPair(int n) {
        return n % 2 == 0;
    }
}
