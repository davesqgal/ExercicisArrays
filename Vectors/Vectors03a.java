package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Vectors03a {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] paraules = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Introdueix la paraula " + (i + 1) + ": ");
            paraules[i] = sc.next();
        }

        for (int j = 0; j < paraules.length; j++)  {
            System.out.println("La paraula nùmero " + ( j + 1) + " es " + paraules[j]);
        }
        
        sc.close();
    }
}