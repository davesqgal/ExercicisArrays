package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Vectors02b {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        
        System.out.print("Quantes paraules vols introduir? ");
        int n = sc.nextInt();
                
        String[] paraules = new String[n];
        String[] vocals = {"a", "e", "i", "o", "u"};

        for (int i = 0; i < paraules.length; i++) {
            System.out.print("Introdueix la paraula " + (i + 1 ) + ": ");
            paraules[i] = sc.next();
        }

        System.out.println("Paraules guardades al vector:");
        for (int i = 0; i < paraules.length; i++) {
            System.out.println("Posició " + i + ": " + paraules[i]);
        }

        for (int i = 0; i < paraules.length; i++) {
            String primeraLletra = paraules[i].substring(0, 1).toLowerCase();

            for (int j = 0; j < vocals.length; j++) {
                if (primeraLletra.equals(vocals[j])) {
                    System.out.println("La paraula " + paraules[i] + " comença por vocal.");
                }
            }
        }

        
        sc.close();
        }
    
}