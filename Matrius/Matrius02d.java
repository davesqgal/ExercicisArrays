package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Matrius02d {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        String paraules[][] = {
            {"Selva", "Riu", "Platja"},
            {"Roig", "Vermell", "Grog"},
            {"OBS", "Word", "Teams"}
        };
        

        
        for (int i = 0; i < paraules.length; i++) {
            for (int j = 0; j < paraules[i].length; j++) {
                System.out.print(paraules[i][j] + "\t");
            }
            System.out.println();
        }

        for (int i = 0; i < paraules.length; i++) {
            for (int j = 0; j < paraules[i].length; j++) {
                System.out.print(paraules[i][j]);
                if (j < paraules.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println(".");
        }
        sc.close();
    }
}