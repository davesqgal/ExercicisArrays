package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Matrius05a {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        Random rand = new Random();

        String matriu[][] = new String[6][4];
        String posibilitats[] = {"OK", "NULL", "ERROR"};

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

        sc.close();
    }
}