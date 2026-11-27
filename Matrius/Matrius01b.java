package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Matrius01b {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        int numeros[][] = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        
        int suma = 0;
        int sumaLinea = 0;

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                suma = suma + numeros[i][j];
                sumaLinea = sumaLinea + numeros[i][j];
                System.out.print(numeros[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("La suma de tots es elements es: " + suma);
        sc.close();
    }
}