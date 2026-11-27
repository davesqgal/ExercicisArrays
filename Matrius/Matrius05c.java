package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Matrius05c {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        Random rand = new Random();

        String matriu[][] = new String[6][4];
        String posibilitats[] = {"OK", "NULL", "ERROR"};
        boolean error = false;
        int nulls[] = new int[4];
        int contError = 0;
        int contNull = 0;
        int contOk = 0;

        for (int i = 0; i < matriu.length; i++) {
            for (int j = 0; j < matriu[i].length; j++) {
                matriu[i][j] = posibilitats[rand.nextInt(posibilitats.length)];
            }
        }

        System.out.println("\t\tV1\tV2\tV3\tV4");
        for (int i = 0; i < matriu.length; i++) {
            System.out.print("Variable " + (i + 1) + "\t");
            for (int j = 0; j < matriu[i].length; j++) {
                System.out.print(matriu[i][j] + "\t");
            }
            System.out.println();
        }

        for (int i = 0; i < matriu.length; i++) {
            error = false;
            for (int j = 0; j < matriu[i].length; j++) {
                if (matriu[i][j].equals("ERROR")) {
                    error = true;
                    break;
                }
            }
            if (error == true) {
            System.out.println("La variable " + (i + 1) + " contiene ERROR.");
            }
        }

        for (int i = 0; i < matriu.length; i++) {
            for (int j = 0; j < matriu[i].length; j++) {
                if (matriu[i][j].equals("NULL")) {
                    nulls[j]++;
                }
            }
        }

        int versioNulls = -1;
        for (int i = 0; i < nulls.length; i++) {
                if (nulls[i]+1 > nulls[i]) {
                    versioNulls = i;
                }
            }
        System.out.println("La versió con més NULLS es la versió " + (versioNulls+1));

        for (int i = 0; i < matriu.length; i++) {
            for (int j = 0; j < matriu[i].length; j++) {
                if (matriu[i][j].equals("ERROR")) {
                    contError++;
                } else if (matriu[i][j].equals("NULL")) {
                    contNull++;
                } else if (matriu[i][j].equals("OK")) {
                    contOk++;
                }
            }
        }
    
        System.out.println("ERROR apareix " + contError + " vegades.");
        System.out.println("NULL apareix " + contNull + " vegades.");
        System.out.println("OK apareix " + contOk + " vegades.");
        sc.close();
    }
}