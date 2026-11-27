package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Llistats02c {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> alumnes = new ArrayList<>();
        String nom = "0";

        System.out.println("Introduixca els noms dels alumnes (fi per a finalitzar): ");

        while (!nom.equalsIgnoreCase("fi")) {
            nom = sc.nextLine();
            if (!nom.equalsIgnoreCase("fi")) {
                alumnes.add(nom);
            } 
        }

        Collections.sort(alumnes, String.CASE_INSENSITIVE_ORDER);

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