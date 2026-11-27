// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String05a {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nomUsuari = {"david1982", "Amparo 1982", "1981Mara", "Desiree 1984", "Juanjo1980"};

        for (int i = 0; i < nomUsuari.length; i++) {
            System.out.println((i+1) + ". " + nomUsuari[i]);
        }

        sc.close();
    }
}