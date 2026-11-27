package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Vectors04a {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] correctes = new int[10];
        Random rand = new Random();

        for (int i = 0; i < correctes.length; i++) {
            correctes[i] = rand.nextInt(4) + 1;
            System.out.println("Resposta correcta " + (i+1) + ": " + correctes[i]);
        }

        
        
        sc.close();
    }
}