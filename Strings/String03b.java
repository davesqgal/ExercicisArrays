// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String03b {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduixca una frase: ");
        String frase = sc.nextLine();
        char primeraLetra = frase.charAt(0);

        System.out.println("La frase introduida es: " + frase);

        if (Character.isUpperCase(primeraLetra)) {
            System.out.println("La primera letra comença en majúscules.");
        } else {
            System.out.println("La primera lletra no comença en majúscules. Es cambiarà a majúscules");
            frase = frase.substring(0, 1).toUpperCase() + frase.substring(1);
            System.out.println(frase);
        }
        

        sc.close();
        }
        
}