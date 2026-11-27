package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Vectors05a {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] usuari = {"David", "Amparo", "Mara", "Desiree", "Juanjo"};
        int[] password = new int[usuari.length];

        Random rand = new Random();
        
        /* Genera contrasenya. Es genera un número random entre 8999 i suma 1000 per a que no
        puga ser menor de 1000 el enter i puga dar problemes no tindre 4 xifres. */
        for (int i = 0; i < password.length; i++) {
            password[i] = 1000 + rand.nextInt(8999);
        }

        for (int i = 0; i < usuari.length; i++) {
            System.out.println("La contrasenya de l'usuari " + usuari[i] + " es: " + password[i]);
        }

        sc.close();
    }

}