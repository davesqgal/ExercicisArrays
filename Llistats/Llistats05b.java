package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Llistats05b {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> jugadors = new ArrayList<>(List.of("David", "Mara", "Amparo", "Juanjo", "Desiree", "Valentina", "Jose", "Judith"));

        ArrayList<String[]> partides = new ArrayList<>();
        ArrayList<String> participants = new ArrayList<>();

        partides.add(new String[]{jugadors.get(0), jugadors.get(1)});
        partides.add(new String[]{jugadors.get(2), jugadors.get(3)});
        partides.add(new String[]{jugadors.get(0), jugadors.get(6)});
        partides.add(new String[]{jugadors.get(4), jugadors.get(5)});
        partides.add(new String[]{jugadors.get(1), jugadors.get(2)});
        partides.add(new String[]{jugadors.get(3), jugadors.get(1)});
        partides.add(new String[]{jugadors.get(4), jugadors.get(2)});
        
        for (int i = 0; i < partides.size(); i++) {
            String guanyador = partides.get(i)[0];
            String perdedor = partides.get(i)[1];
            System.out.println("Partida " + (i + 1) + ": " + guanyador + " ha guanyat a " + perdedor);
        }

        for (int i = 0; i < partides.size(); i++) {
            String guanyador = partides.get(i)[0];
            String perdedor = partides.get(i)[1];

            if (!participants.contains(guanyador)) {
                participants.add(guanyador);
            } 
            if (!participants.contains(perdedor)) {
                participants.add(perdedor);
            }
        }

        System.out.println("El jugadors participants al torneig han sigut:");
        for (int i = 0; i < participants.size(); i++) {
            System.out.println((i + 1) + ". " + participants.get(i));
        }


        sc.close();
    }
}