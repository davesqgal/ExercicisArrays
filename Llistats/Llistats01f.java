package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;

public class Llistats01f {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduixca el valors que vol almatzenar en la llista. Per a sortir, fique un número negatiu:");
        
        ArrayList<Integer> numeros = new ArrayList<>();
        int numeroIntroduit = 0;
        int sumaTotal = 0;
        int OrdreNum = 0;
                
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

        System.out.print("El numeros parells intruduits son: ");
        for (int i = 0; i < numeros.size(); i++){
            if (numeros.get(i) % 2 == 0) {
                System.out.print(numeros.get(i) + " ");
            }
        }

        System.out.println();
        System.out.print("El numeros imparells intruduits son: ");
        for (int i = 0; i < numeros.size(); i++){
            if (numeros.get(i) % 2 != 0) {
                System.out.print(numeros.get(i) + " ");
            }
        }

        System.out.println("Quin número vol borrar?");
        for (int i = 0; i < numeros.size(); i++){
            OrdreNum++;
            System.out.println(OrdreNum + ". " + numeros.get(i));
        }
        System.out.println("Escriga el número que desitja borrar: ");
        int delete = sc.nextInt() -1;

        while (delete < 0 || delete >= numeros.size()) {
            System.out.println("Trie una opció vàlida: ");
            delete = sc.nextInt() -1;
        }

        numeros.remove(delete);
        
        System.out.println("El número s'ha eliminat.");
        for (int i = 0; i < numeros.size(); i++){
            System.out.print(numeros.get(i) + " ");
        }


        sc.close();
    }
}