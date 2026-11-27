package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Llistats03a {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        Random rand = new Random();
        int dia = 0;

        ArrayList<Integer> temperatures = new ArrayList<>();
                
        for (int i = 0; i < 30; i++) {
            temperatures.add(rand.nextInt(20)+17);
            dia++;
            System.out.println("Día " + dia + ": " + temperatures.get(i) + "º C.");
            
        }

        



        sc.close();
    }
}