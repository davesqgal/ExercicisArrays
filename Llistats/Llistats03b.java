package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Llistats03b {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        Random rand = new Random();
        int dia = 0;
        int suma = 0;
        int maxima = 0;

        ArrayList<Integer> temperatures = new ArrayList<>();
                
        for (int i = 0; i < 30; i++) {
            temperatures.add(rand.nextInt(20)+17);
            suma = suma + temperatures.get(i);
            dia++;
            System.out.println("Día " + dia + ": " + temperatures.get(i) + "ºC.");
        }

        int mitjana = suma / temperatures.size();
        System.out.println("La temperatura mitjana del mes es " + mitjana +"ºC.");

        for (int i = 0; i < temperatures.size(); i++) {
            if (temperatures.get(i) > maxima) {
                maxima = temperatures.get(i);
            }
        }
        System.out.println("La temperatura máxima d'aquest mes ha sigut " + maxima + "ºC.");
        
        System.out.println("Els dies mes calurosos del mes, amb " + maxima + "ºC han sigut:");
        for (int i = 0; i < temperatures.size(); i++) {
            if (temperatures.get(i) >= mitjana) {
                System.out.println("El  día " + (i + 1) + " amb " + temperatures.get(i) + "ºC.");
            }
        }
        
        sc.close();
    }
}