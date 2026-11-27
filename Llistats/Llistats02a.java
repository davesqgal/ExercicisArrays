package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;

public class Llistats02a {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduixca els noms dels alumnes (fi per a finalitzar): ");
                
        ArrayList<String> alumnes = new ArrayList<>();
        String nom = "0";
        
        nom = sc.next();
        while (!nom.equalsIgnoreCase("fi")) {
            nom = sc.next();
            if (!nom.equalsIgnoreCase("fi")) {
                alumnes.add(nom);
            } 
        }

        sc.close();
    }
}