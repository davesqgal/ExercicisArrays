package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;

public class Llistats02b {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduixca els noms dels alumnes (fi per a finalitzar): ");
                
        ArrayList<String> alumnes = new ArrayList<>();
        String nom = "0";
        
        while (!nom.equalsIgnoreCase("fi")) {
            nom = sc.next();
            if (!nom.equalsIgnoreCase("fi")) {
                alumnes.add(nom);
            } 
        }

        System.out.print("Alumnes matrículats: "); 
        for (int i = 0; i < alumnes.size(); i++) {
            System.out.print(alumnes.get(i)); 
            if (i < alumnes.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(".");

        sc.close();
    }
}