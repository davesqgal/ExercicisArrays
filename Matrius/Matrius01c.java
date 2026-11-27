package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Matrius01c {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        int numeros[][] = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        
        int suma = 0;
        int sumaLinea = 0;
        int major = numeros[0][0];
        int menor = numeros[0][0];

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                suma = suma + numeros[i][j];
                sumaLinea = sumaLinea + numeros[i][j];
                System.out.print(numeros[i][j] + "\t");
                if (numeros[i][j] > major) {
                    major = numeros[i][j];
                }
                if (numeros[i][j] < menor) {
                    menor = numeros[i][j];
                }
            }
            System.out.println();
        }
        System.out.println("La suma de tots es elements es: " + suma);
        System.out.println("El numero menor es: " + menor);
        System.out.println("El numero major es: " + major);
        
        sc.close();
    }
}