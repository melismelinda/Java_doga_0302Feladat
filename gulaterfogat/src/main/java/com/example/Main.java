/*
* File: Main.java
* Author: Melis Melinda
* Copyright: 2026, Melis Melinda
* Group: Szoft II E
* Date: 2026-11-29
* Github: https://github.com/melismelinda/Java_doga_0302Feladat.git
* Licenc: MIT
*/


package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Melis Melinda, II-E, 2026-11-29");
        System.out.println("A program kiszámolja egy négyzet alapú gúla térfogatát.");


        Scanner scanner = new Scanner(System.in);

        System.out.println("Magasság: ");
        String magassagStr = scanner.nextLine();
        double magassag = Double.parseDouble(magassagStr);

        System.out.println("Négyzet oldala: ");
        String oldalStr = scanner.nextLine();
        double oldal = Double.parseDouble(oldalStr);

        scanner.close ();

        double terfogat = (Math.pow(oldal, 2) * magassag) / 3.0;


        System.out.println("Térfogat: " + terfogat);
    }


}