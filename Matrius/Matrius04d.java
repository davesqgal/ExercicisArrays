package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Matrius04d {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int notes[][] = new int [5][4];
        
        double mitjana = 0;
        int columnes = notes[0].length;
        double sumaColumnes[] = new double[4];
        
        System.out.println("Alumnes:\tAsignatura1\tAsignatura2\tAsignatura3\tAsignatura4\tMitjana:");

        // He ficat el random en (7)+3, perque si no, la posibilitat d'aprobar-ho tot era molt baixeta.
        // D'aquesta forma, asegurant que la nota mínima es un 3, hi ha mes posibilitats d'aprobar.
        for (int i = 0; i < notes.length; i ++) {
            for (int j = 0; j < notes[i].length; j++) {
                notes[i][j] = rand.nextInt(7)+3;
            }
        }
        for (int i = 0; i < notes.length; i ++) {
            System.out.print("Alumne " + (i+1) + "\t");
            for (int j = 0; j < notes[i].length; j++) {
                System.out.print(notes[i][j] + "\t\t");
                mitjana = mitjana + notes[i][j];
                
            }
            System.out.println("La mitjana del alumne " + (i+1) + " es: " + ((double) mitjana / columnes));
            mitjana = 0;
        }
        System.out.println("----------------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < notes.length; i ++) {
            for (int j = 0; j < notes[i].length; j++) {
                sumaColumnes[j] = sumaColumnes[j] + notes[i][j];
            }
        }

        System.out.print("Suma: \t\t");
        for (int j = 0; j < sumaColumnes.length; j++) {
            System.out.print((int)sumaColumnes[j] + "\t\t");
            mitjana = mitjana + sumaColumnes[j];
        }
        System.out.println("La mitjana del total es: " + ((double)mitjana / sumaColumnes.length));
        
        System.out.print("Mitjanes: \t");
        for (int j = 0; j < sumaColumnes.length; j++) {
            System.out.print((sumaColumnes[j] / notes.length) + "\t\t");
        }
        System.out.println("La mitjana del total es: " + (((double)mitjana / sumaColumnes.length) / notes.length));
        mitjana = 0;
        
        for (int i = 0; i < notes.length; i++) {
            boolean aprobat = true;

            for (int j = 0; j < notes[i].length; j++) {
                if (notes[i][j] < 5) {
                    aprobat = false;
                    break;
                }
            }
            if (aprobat) {
            System.out.println("L'alumne " + (i + 1) + " ha aprobat totes les asignatures.");
            }
        }
        

        sc.close();
    }
}