// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String04a {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] emails = {"davesqgal@alu.edu.gva.es", "adame_amp@gva.es", "esquivel_dav@gva.es", "desquivelgalagmail.com", "jjmeronyo@gmail.com"};

        for (int i = 0; i < emails.length; i++) {
            System.out.println((i+1) + ". " + emails[i]);
        }

        sc.close();
    }
}