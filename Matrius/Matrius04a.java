package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Matrius04a {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int notes[][] = new int [5][4];
        
        double mitjana = 0;
        int columnes = notes[0].length;

        System.out.println("\t\tAsignatura1\tAsignatura2\tAsignatura3\tAsignatura4\t");

        for (int i = 0; i < notes.length; i ++) {
            for (int j = 0; j < notes[i].length; j++) {
                notes[i][j] = rand.nextInt(10);
            }
        }
        for (int i = 0; i < notes.length; i ++) {
            System.out.print("Alumne " + (i+1) + "\t");
            for (int j = 0; j < notes[i].length; j++) {
                System.out.print(notes[i][j] + "\t\t");
                mitjana = mitjana + notes[i][j];
                
            }
            System.out.println("La mitjana es: " + ((double) mitjana / columnes));
            mitjana = 0;
        }

        sc.close();
    }
}