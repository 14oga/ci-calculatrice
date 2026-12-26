package com.dclic.calculatrice;

public class App {

    public static void main(String[] args) {
        Calculatrice calc = new Calculatrice();
        System.out.println("CI Calculatrice - D-CLIC DevOps");
        System.out.println("2 + 3 = " + calc.additionner(2, 3));
        System.out.println("10 - 4 = " + calc.soustraire(10, 4));
        System.out.println("6 x 7 = " + calc.multiplier(6, 7));
        System.out.println("9 / 2 = " + calc.diviser(9, 2));
    }
}
