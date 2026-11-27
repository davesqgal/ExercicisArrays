package Vectors;
// Autor: David Esquivel Gala - CEEDCV - 1º DAM

public class Vectors01d {
    public static void main(String[] args) {

        int[] numeros = {2, -5, 8, 10, -12, 15, 19, 43};
        int positius = 0;
        int negatius = 0;
        int suma = 0;
        int vectors = 0;
        int maxim = numeros[0];
        int posicio = 0;

        System.out.println("Contingut del vector: ");
        for (int i = 0; i < numeros.length; i++) {
            if (numeros [i] < 0) {
                negatius++;
            } else if (numeros [i] >= 0) {
                positius++;
            }
            if (numeros [i] > maxim) {
                maxim = numeros[i];
                posicio = i;
            }
            suma = suma + numeros[i];
            vectors++;
            System.out.println("Posició del vector " + i + ": " + numeros[i]);
            
        }
        System.out.println("Nombres positius: " + positius);
        System.out.println("Nombres negatius: " + negatius);
        System.out.println("La suma del valors del vector es: " +suma);
        System.out.println("La mitjana del valors del vector es: " + (suma / vectors));
        System.out.println("El valor màxim es: " + maxim + " i es troba a la posició " + posicio);
    }
    
}