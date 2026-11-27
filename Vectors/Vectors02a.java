package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Vectors02a {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantes paraules vols introduir? ");
        int n = sc.nextInt();

        String[] paraules = new String[n];
        
        for (int i = 0; i < paraules.length; i++) {
            System.out.print("Introdueix la paraula " + (i + 1 ) + ": ");
            paraules[i] = sc.next();
        }

        System.out.println("Paraules guardades al vector:");
        for (int i = 0; i < paraules.length; i++) {
            System.out.println("Posició " + i + ": " + paraules[i]);
        }
        
        sc.close();
        }
    
}