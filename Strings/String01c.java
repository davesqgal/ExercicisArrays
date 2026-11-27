// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String01c {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduixca la seua contrasenya:" );
        String password = sc.next();
        int contSeguretat = 0;
        int longitudPass = password.length();
        
        if (longitudPass >= 8) {
        System.out.println("El password conté mes de 8 caracters.");
        } else if (longitudPass <8) {
        System.out.println("El password conté menys de 8 caracters.");
        contSeguretat++;
        }

        if (contSeguretat == 0) {
            System.out.println("El password es molt segur!");
        } else if (contSeguretat == 1) {
            System.out.println("El password es segur.");
        } else if (contSeguretat >= 2) {
            System.out.println("El password es molt insegur. Cambia'l!!");
        }

        sc.close();
        }
        
}