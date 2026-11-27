// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String05d {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nomUsuari = { "david1982", "Amparo 1982", "81Mara", "Desi 84", "Juanjo1980" };
        
        for (int i = 0; i < nomUsuari.length; i++) {
            System.out.println((i + 1) + ". " + nomUsuari[i]);
        }

        for (int i = 0; i < nomUsuari.length; i++) {
            while (Character.isDigit(nomUsuari[i].charAt(0))) {
                System.out.println(nomUsuari[i] + " no comença amb una lletra, no es vàlid.");
                System.out.print("Per favor, introduixca un nou nom d'usuari per a " + nomUsuari[i] + ": ");
                nomUsuari[i] = sc.nextLine();
            }
                        
            while (nomUsuari[i].length() < 8) {
                System.out.println(nomUsuari[i] + " té menys de 8 caracters. No és vàlid.");
                System.out.print("Per favor, introduixca un nou nom d'usuari vàlid per a " + nomUsuari[i] + ": ");
                nomUsuari[i] = sc.nextLine();
            } 
                        
            while (nomUsuari[i].contains(" ")) {
                System.out.println(nomUsuari[i] + " conté un espai, no es vàlid.");
                System.out.print("Per favor, introduixca un nou nom d'usuari vàlid per a " + nomUsuari[i] + ": ");
                nomUsuari[i] = sc.nextLine();
            } 
        
            while (!nomUsuari[i].matches("[\\p{L}\\p{N}]+")) {
                System.out.println(nomUsuari[i] + " té caràcters no alfanumérics, no es vàlid.");
                System.out.print("Per favor, introduixca un nou nom d'usuari per a " + nomUsuari[i] + ": ");
                nomUsuari[i] = sc.nextLine();
            }
        }

        System.out.println("Els nous noms d'usuari modificats son:");
        for (int i = 0; i < nomUsuari.length; i++) {
            System.out.println((i + 1) + ". " + nomUsuari[i]);
        }

        sc.close();
    }
}