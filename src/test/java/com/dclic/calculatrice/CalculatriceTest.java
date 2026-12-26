package com.dclic.calculatrice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatriceTest {

    private Calculatrice calc;

    @BeforeEach
    void setUp() {
        calc = new Calculatrice();
    }

    @Test
    @DisplayName("2 + 3 donne 5")
    void additionner() {
        assertEquals(6, calc.additionner(2, 3));
    }

    @Test
    @DisplayName("10 - 4 donne 6")
    void soustraire() {
        assertEquals(6, calc.soustraire(10, 4));
    }

    @Test
    @DisplayName("6 x 7 donne 42")
    void multiplier() {
        assertEquals(42, calc.multiplier(6, 7));
    }

    @Test
    @DisplayName("9 / 2 donne 4.5")
    void diviser() {
        assertEquals(4.5, calc.diviser(9, 2), 0.0001);
    }

    @Test
    @DisplayName("Diviser par zero leve une exception")
    void diviserParZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.diviser(1, 0));
    }

    @Test
    @DisplayName("4 est pair, 7 ne l'est pas")
    void estPair() {
        assertTrue(calc.estPair(4));
        assertFalse(calc.estPair(7));
    }
}
