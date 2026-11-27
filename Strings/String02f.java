// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.Scanner;

public class String02f {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nomFitxers = {"image.jpg", "Llibreria.dll", "Video.mkv", "Musica.mp3", "calcul.xls", "text.txt", "pagina.html", "Mis documentos.txt", "foto", "Visual Studio"};


        for (int i = 0; i < nomFitxers.length; i++ ){
            System.out.println((i+1) + ". " + nomFitxers[i]);
        }

        for (String texto : nomFitxers) {
            if (texto != null && !texto.contains(".")) {
                System.out.println(texto + " no té extensió.");
            }
        }

        for (String texto : nomFitxers) {
            if (texto != null && texto.endsWith(".txt")) {
                System.out.println(texto + " és un archiu de text.");
            }
        }

        for (String texto : nomFitxers) {
            if (texto != null && texto.contains(" ")) {
                System.out.println(texto + " te espais.");
            }
        }

        for (int i = 0; i < nomFitxers.length; i++) {
            nomFitxers[i] = nomFitxers[i].toLowerCase();
            System.out.println((i+1) + ". " + nomFitxers[i]);
        }
        
        for (int i = 0; i < nomFitxers.length; i++ ){
            int posPunt = nomFitxers[i].lastIndexOf(".");

            if (posPunt > 0) {
                System.out.println((i+1) + ". " + nomFitxers[i].substring(0, posPunt));
            } else {
                System.out.println((i+1) + ". " + nomFitxers[i]);
            }
        }


        sc.close();
        }
        
}