package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Llistats02d {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> alumnes = new ArrayList<>();
        String nom = "0";
        
        System.out.println("Introduixca els noms dels alumnes (fi per a finalitzar): ");

        while (!nom.equalsIgnoreCase("fi")) {
            nom = sc.next();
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
            System.out.println();

            System.out.print("Busque un alumne: ");
            String alumneBuscat = sc.next();
            int posicio = -1;

            for (int i = 0; i < alumnes.size(); i++) {
                if (alumnes.get(i).equalsIgnoreCase(alumneBuscat)) {
                    posicio = i;
                    break;
                }
            }

            if (posicio != -1) {
                System.out.println("===L'alumne " + alumnes.get(posicio) + " esta matriculat.===");
            } else {
                System.out.println("===L'alumne " + alumneBuscat + " no esta matriculat.===");
            }


        sc.close();    
    }
}