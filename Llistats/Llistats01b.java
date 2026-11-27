package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;

public class Llistats01b {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduixca el valors que vol almatzenar en la llista. Per a sortir, fique un número negatiu:");
        
        ArrayList<Integer> numeros = new ArrayList<>();
        int numeroIntroduit = 0;
        
        while (numeroIntroduit >= 0) {
            numeros.add(sc.nextInt());
            numeroIntroduit = numeros.getLast();
        }

        for (int i = 0; i < numeros.size(); i++){
            System.out.print(numeros.get(i) + " ");
        }

        sc.close();
    }
}