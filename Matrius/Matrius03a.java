package Matrius;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class Matrius03a {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        int tempsExecucio[][] = {
            {120, 520, 900, 25},
            {360, 720, 280, 140},
            {10, 80, 175, 920}
        };
        
        for (int i = 0; i < tempsExecucio.length; i++) {
            for (int j = 0; j < tempsExecucio[i].length; j++) {
                System.out.print(tempsExecucio[i][j] + "\t");
            }
            System.out.println();
        }
        
        sc.close();
    }
}