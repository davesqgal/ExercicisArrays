package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Vectors04d {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] respostes = new int[10];
        int[] correctes = new int[10];

        int numCorrectes = 0;
        int numIncorrectes = 0;
        int numSinContestar = 0;

        Random rand = new Random();

        for (int i = 0; i < correctes.length; i++) {
            correctes[i] = rand.nextInt(4) + 1;
        }
        
        for (int j = 0; j < respostes.length; j++) {
            int resposta = -1; 

            System.out.print("Introduixa la resposta a la pregunta " + (j+1) + ": ");
            
            while (resposta < 0 || resposta > 4) {
                resposta = sc.nextInt();
            
                if (resposta < 0 || resposta > 4) {
                    System.out.print("Per favor, responga amb una opció correcta (1/4) ó Zero (0) per a dixarla sense respondre):");
                    
                }
            }
            respostes[j] = resposta;
        }

/*          for (int k = 0; k < respostes.length; k++) {
            System.out.println("Resposta nùmero " + (k+1) + ": " + respostes[k]);
        }
*/

        for (int k = 0; k < respostes.length; k++) {
            if (respostes[k] == correctes[k]) {
                System.out.println("La pregunta " + (k+1) + " es correcta");
                numCorrectes++;
            } else if (respostes[k] == 0) {
                System.out.println("La pregunta " + (k+1) + " no ha sigut contestada.");
                numSinContestar++;
            } else if (respostes[k] != correctes[k]) {
                System.out.println("La pregunta " + (k+1) + " es incorrecta");
                numIncorrectes++;
            }
        }
        System.out.println("Total pregutes correctes: " + numCorrectes);
        System.out.println("Total pregutes incorrectes: " + numIncorrectes);
        System.out.println("Total pregutes sense contestar: " + numSinContestar);

        double nota = 0;

        nota = numCorrectes - 0.33 * numIncorrectes / 10;

        System.out.println("Nota final: " + nota);
        
        sc.close();
    }
}