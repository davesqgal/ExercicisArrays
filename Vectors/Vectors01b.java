package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

public class Vectors01b {
    public static void main(String[] args) {

        int[] numeros = {2, -5, 8, 10, -12, 15, 19, 23};
        int positius = 0;
        int negatius = 0;

        System.out.println("Contingut del vector: ");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros [i] < 0) {
                negatius++;
            } else if (numeros [i] >= 0) {
                positius++;
            }
            System.out.println("Posició del vector " + i + ": " + numeros[i]);
            
        }
        System.out.println("Nombres positius: " + positius);
        System.out.println("Nombres negatius: " + negatius);
        }
    
}