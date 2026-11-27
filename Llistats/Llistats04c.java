package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Llistats04c {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        Random rand = new Random();
        
        ArrayList<Integer> temps = new ArrayList<>();
        int sumaTemps = 0;
        int sospitosos = 0;
        
        // No posaba a l'exercici el numero d'usuaris. He ficat 20.
        for (int i = 0; i < 20; i++) {
            temps.add(rand.nextInt(99)+1);
            sumaTemps = sumaTemps + temps.get(i);
            System.out.println("L'usuari " + (i+1) + " ha tardat " + temps.get(i) + " en respondre.");
        }
        System.out.println("El temps mitja de realització de l'examen a sigut: " + (sumaTemps / temps.size() + " segons."));

        for (int i = 0; i < temps.size(); i++ ) {
            if (temps.get(i) < 10) {
                if (sospitosos == 0) {
                    System.out.print("Els usuaris que han respost en menys de 10 segons, son: ");
                } else {
                    System.out.print(", ");
                }
                System.out.print(i+1);
                sospitosos++;
            }
        }
        if (sospitosos == 0) {
            System.out.print("No hi ha ningún usuari que haja respost en menys de 10 segons");
        }
        System.out.println(".");

        int mitjaUsers = 0;
        for (int i = 0; i < temps.size(); i++) {
            if (temps.get(i) >= 20 && temps.get(i) <=60) {
                mitjaUsers++;
            }
        }

        System.out.println("El numero d'usuaris que han tardat entre 20 y 60 segons en fer respondre son " + mitjaUsers + ", que correspon a un " + ((double)mitjaUsers / temps.size()) * 100 + "%.");

        sc.close();
    }
}