// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String04b {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] emails = {"davesqgal@alu.edu.gva.es", "adame_amp@gva.es", "esquivel_dav@gva.es", "desquivelgalagmail.com", "jjmeronyo@gmail.com"};
        int tenenCom = 0;
        int tenenEs = 0;

        for (int i = 0; i < emails.length; i++) {
            System.out.println((i+1) + ". " + emails[i]);
        }

        for (String texto : emails) {
            if (texto != null && !texto.contains("@")) {
                System.out.println(texto + " li falta la @.");
            }
            if (texto != null && texto.endsWith(".es")) {
                tenenEs++;
            }
            if (texto != null && texto.endsWith(".com")) {
                tenenCom++;
            }
        }

        System.out.println(tenenEs + " acaben en .es.");
        System.out.println(tenenCom + " acaben en .com.");
        
        sc.close();
        }
        
}