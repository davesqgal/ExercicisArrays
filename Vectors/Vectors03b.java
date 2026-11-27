package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Vectors03b {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] paraules = new String[10];
        boolean repetides = false;

        for (int i = 0; i < 10; i++) {
            System.out.print("Introdueix la paraula " + (i + 1) + ": ");
            paraules[i] = sc.next();
        }

        for (int j = 0; j < paraules.length; j++) {
            for (int k = j + 1; k < paraules.length; k++) {
                if (paraules[j].equalsIgnoreCase(paraules[k])) {
                    repetides = true;
                    System.out.println("Paraula repetida: " + paraules[j]);
                    break;
                }
            }
        }
        if (!repetides) {
                System.out.println("No hi ha cap paraula repetida.");
            }
        sc.close();
    }

}