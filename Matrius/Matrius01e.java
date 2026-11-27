package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Matrius01e {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numeros[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 }
        };

        int suma = 0;
        int sumaLinea = 0;
        int sumaColumna[] = new int[4];
        int sumaTotal = 0;
        int major = numeros[0][0];
        int menor = numeros[0][0];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print(("Fila " + (i + 1) + ":\t"));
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
            System.out.println("La suma es: " + sumaLinea + "\t" + "La mitjana es: " + (sumaLinea / numeros[i].length));
            sumaLinea = 0;
        }

        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros[i].length; j++) {
                sumaColumna[j] = sumaColumna[j] + numeros[i][j];
            }
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.print("Suma: \t");
        for (int i = 0; i < sumaColumna.length; i++) {
            System.out.print(sumaColumna[i] + "\t");
            sumaTotal = sumaTotal + sumaColumna[i];
        }
        System.out.println("La suma es: " + sumaTotal + "\t" + "La mitjana es: " + (sumaTotal / sumaColumna.length));
        
        System.out.println("--------------------------------------------------------------------------");

        System.out.println("La suma de tots es elements es: " + suma);
        System.out.println("El numero menor es: " + menor);
        System.out.println("El numero major es: " + major);

        sc.close();
    }
}