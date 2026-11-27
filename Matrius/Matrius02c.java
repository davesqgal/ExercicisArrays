package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Matrius02c {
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
        
        System.out.println();

        for (int i = 0; i < paraules.length; i++) {
            for (int j = 0; j < paraules[i].length; j++) {
                if (paraules[i][j].length() > 5) {
                    System.out.println(paraules[i][j] + " té més de 5 lletres.");
                    paraules[i][j] = "*";
                }
            }
        }

        for (int i = 0; i < paraules.length; i++) {
            for (int j = 0; j < paraules[i].length; j++) {
                System.out.print(paraules[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println();

        for (int i = 0; i < paraules.length; i++) {
            for (int j = 0; j < paraules[i].length; j++) {
                if (paraules[i][j].matches("^[aeiouAEIOU].*")) {
                    System.out.println(paraules[i][j] + " comença per vocal.");
                    paraules[i][j] = "-";
                }
            }
        }
        
        for (int i = 0; i < paraules.length; i++) {
            for (int j = 0; j < paraules[i].length; j++) {
                System.out.print(paraules[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}