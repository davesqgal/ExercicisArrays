// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String05b {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nomUsuari = {"david1982", "Amparo 1982", "81Mara", "Desiree 1984", "Juanjo1980"};

        for (int i = 0; i < nomUsuari.length; i++) {
            System.out.println((i+1) + ". " + nomUsuari[i]);
        }

        for (String texto : nomUsuari) {
            if (!Character.isDigit(texto.charAt(0))) {
                System.out.println(texto + " comença amb una lletra, es vàlid.");
            } else {
                System.out.println(texto + " no comença amb una lletra, no es vàlid.");
            }
        }

        for (String texto : nomUsuari) {
            int numeroCaract = texto.length();
            if (numeroCaract < 8) {
                System.out.println(texto + " té menys de 8 caracters. No és vàlid.");
            } else if (numeroCaract >= 8) {
                System.out.println(texto + " té mes de 8 caracters. Es vàlid.");
            }
        }

        for (String texto : nomUsuari) {
            if (texto.contains(" ")) {
                System.out.println(texto + " conté un espai, no es vàlid.");
            } else {
                System.out.println(texto + " no te espais, es vàlid.");
            }
        }

        sc.close();
    }
}