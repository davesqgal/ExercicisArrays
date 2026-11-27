package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Matrius03d {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        int tempsExecucio[][] = {
            {120, 520, 900, 25, 260},
            {360, 720, 280, 140, 820},
            {10, 80, 175, 920, 720},
            {820, 540, 400, 90, 180}
        };

        int suma = 0;
        int columna[] = new int [5];
        int sumaColumna = 0;
        int mesRapida = 5000;
        int colRapida = 0;
        int mesLenta = 0;
        int colLenta = 0;
        
        System.out.println("Funcions:\t\tExecució 1\tExecució 2\tExecució 3\tExecució 4\tExecució 5\tMitjanes");

        for (int i = 0; i < tempsExecucio.length; i++) {
            System.out.print("Funció " + (i+1) + "\t\t");
            for (int j = 0; j < tempsExecucio[i].length; j++) {
                suma = suma + tempsExecucio[i][j];
                System.out.print(tempsExecucio[i][j] + " ms "+ "\t\t");
            }
            System.out.println("El temps mitja d'aquestes funcions es: " + (suma / tempsExecucio[i].length + " ms"));
            suma = 0;
        }

        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < tempsExecucio.length; i++) {
            for (int j = 0; j < tempsExecucio[i].length; j++) {
                columna[j] = columna[j] + tempsExecucio[i][j];
                sumaColumna = sumaColumna + columna[j];
                }
            }
        
        for (int i = 0; i < columna.length; i++) {
            if (columna[i] > mesLenta) {
                mesLenta = columna[i];
                colLenta = i;
            }
            if (columna[i] < mesRapida) {
                mesRapida = columna[i];
                colRapida = i;
            }
        }

        System.out.print("Total Execucions: \t");
        for (int i = 0; i < columna.length; i++) {
        System.out.print(columna[i] + " ms" + "\t\t");
        }

        System.out.println("El temps mitja de totes les funcions es: " + (sumaColumna / columna.length) + " ms");
        System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------");
        
        System.out.println("La execució més rapida ha sigut la número " + colRapida + ": " + mesRapida + " ms.");
        System.out.println("La execució més lenta ha sigut la número " + colLenta + ": " + mesLenta + " ms.");

        for (int i = 0; i < columna.length - 1; i++ ){
            if (columna[i+1] > columna[i]) {
                System.out.println("La funció " + (i+2) + " ha millorat " + (columna[i+1]-columna[i]) + " ms respecte a la funció " + (i+1));
            }
        }

        sc.close();
    }
}