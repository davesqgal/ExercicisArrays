package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Llistats02e {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> alumnes = new ArrayList<>();
        String nom = "0";
        int opcio = 0;

        System.out.println("Introduixca els noms dels alumnes (fi per a finalitzar): ");

        while (!nom.equalsIgnoreCase("fi")) {
            nom = sc.nextLine();
            if (!nom.equalsIgnoreCase("fi")) {
                alumnes.add(nom);
            }
        }

        while (opcio != 5) {
            System.out.println("Seleccione una opció:");
            System.out.println("1. Mostrar llistat d'alumnes matriculats.");
            System.out.println("2. Buscar un alumne.");
            System.out.println("3. Afegir un alumne.");
            System.out.println("4. Eliminir un alumne.");
            System.out.println("5. Sortir del programa");

            opcio = sc.nextInt();
            sc.nextLine();

            if (opcio == 1) {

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

            } else if (opcio == 2) {

            System.out.print("Busque un alumne: ");
            String alumneBuscat = sc.nextLine();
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

            System.out.println();
            
            } else if (opcio == 3) {

                System.out.print("Quin alumne vol matricular?: ");
                alumnes.add(sc.nextLine());
                System.out.println();
                System.out.println("===" + alumnes.getLast() + " s'ha matriculat.===");

                System.out.println();
                
            } else if (opcio == 4) {

                System.out.print("Quin alumne vol llevar la matrícula?: ");
                    nom = sc.nextLine();
                        if (alumnes.contains(nom)) {
                            alumnes.remove(nom);
                            System.out.println("===L'alumne " + nom + " s'ha eliminat.===");
                        } else {
                            System.out.println("===No s'ha encontrat la matricula de " + nom + ".===");
                        }
                        System.out.println();
                    
                
                    System.out.println();
                
            } else if (opcio == 5) {

                System.out.println("Eixint del programa...");
                sc.close();
                return;

            } else {

                System.out.println("opció incorrecta, seleccione una opció correcta, per favor: ");

            }
        }
        
        sc.close();
    }
}