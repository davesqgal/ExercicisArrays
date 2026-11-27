package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;
import java.util.Random;

public class Vectors05c {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] usuari = { "David", "Amparo", "Mara", "Desiree", "Juanjo" };
        int usuariOK = -1;
        int[] password = new int[usuari.length];
        int passOK = -2;

        Random rand = new Random();

        /*
         * Genera contrasenya. Es genera un número random entre 8999 i suma 1000 per a
         * que no
         * puga ser menor de 1000 el enter i puga dar problemes no tindre 4 xifres.
         */
        for (int i = 0; i < password.length; i++) {
            password[i] = 1000 + rand.nextInt(9000);
            System.out.println(usuari[i] + " - " + password[i]);
        }

        while (usuariOK != passOK) {   

            usuariOK = -1;
            passOK = -2;
            System.out.print("Introduixca el nom d'usuari (fi per a sortir): ");
            while (usuariOK == -1) {
                String loginUsuari = "0";
                loginUsuari = sc.next();
                for (int i = 0; i < usuari.length; i++) {
                    if (loginUsuari.equals(usuari[i])) {
                        usuariOK = i;
                    } else if (loginUsuari.equalsIgnoreCase("fi")) {
                        System.out.println("Eixint del sistema...");
                        sc.close();
                        return;
                    }
                }
                if (usuariOK != -1) {
                    System.out.println("Usuari correcte. Benvingut usuari nº " + usuariOK + " " + usuari[usuariOK]);
                } else {
                    System.out.print("Usuari incorrecte. Torne a introduir el nom d'usuari: ");
                }
            }

            System.out.print("Introduixca la contrasenya: ");

            while (passOK == -2) {
                int loginPass = 0;
                loginPass = sc.nextInt();
                for (int i = 0; i < password.length; i++) {
                    if (loginPass == password[i]) {
                        passOK = i;
                    }
                }
                if (passOK == -2) {
                    System.out.print("Password incorrecte. Torne a introduir el password: ");
                }
            }
        }
        System.out.println("Contraseña correcta. Benvingut " + usuariOK + " " + usuari[usuariOK]);
        sc.close();
    }
}