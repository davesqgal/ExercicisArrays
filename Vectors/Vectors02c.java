package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Vectors02c {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        
        System.out.print("Quantes paraules vols introduir? ");
        int n = sc.nextInt();
                
        String[] paraules = new String[n];
        String[] vocales = {"a", "e", "i", "o", "u"};
        String mesLlarga = "0";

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

            for (int j = 0; j < vocales.length; j++) {
                if (primeraLletra.equals(vocales[j])) {
                    System.out.println("La paraula '" + paraules[i] + "'' comença por vocal.");
                }
            }
        }

        for (int i = 0; i < paraules.length; i++) {
            if (paraules[i].length() > mesLlarga.length()) {
                mesLlarga = paraules[i];
            }
        }
        System.out.print("La paraula mes llarga es '" + mesLlarga + "'', y té " + mesLlarga.length() + " lletres.");

        
        sc.close();
        }
    
}