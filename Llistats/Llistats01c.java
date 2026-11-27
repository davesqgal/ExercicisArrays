package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;

public class Llistats01c {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduixca el valors que vol almatzenar en la llista. Per a sortir, fique un número negatiu:");
        
        ArrayList<Integer> numeros = new ArrayList<>();
        int numeroIntroduit = 0;
        int sumaTotal = 0;
        
        while (numeroIntroduit >= 0) {
            numeros.add(sc.nextInt());
            numeroIntroduit = numeros.getLast();
        }

        for (int i = 0; i < numeros.size(); i++){
            System.out.print(numeros.get(i) + " ");
        }

        System.out.println();

        System.out.println("S'han introduit " + numeros.size() + " números");

        for (int i = 0; i < numeros.size(); i++){
            sumaTotal = sumaTotal + numeros.get(i);
        }

        System.out.println("La suma de tots el números es: " + sumaTotal);

        sc.close();
    }
}