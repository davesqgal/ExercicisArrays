package Llistats;

// Autor: David Esquivel Gala - CEEDCV - 1º DAM

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Llistats05c {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> jugadors = new ArrayList<>(List.of("David", "Mara", "Amparo", "Juanjo", "Desiree", "Valentina", "Jose", "Judith"));

        ArrayList<String[]> partides = new ArrayList<>();
        ArrayList<String> participants = new ArrayList<>();
        int partidesGanades[] = new int[8];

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

        for (int i = 0; i < partides.size(); i++) {
            if (partides.get(i)[0].equals(jugadors.get(0))) {
                partidesGanades[0]++;
            } else if (partides.get(i)[0].equals(jugadors.get(1))) {
                partidesGanades[1]++;
            } else if (partides.get(i)[0].equals(jugadors.get(2))) {
                partidesGanades[2]++;
            } else if (partides.get(i)[0].equals(jugadors.get(3))) {
                partidesGanades[3]++;
            } else if (partides.get(i)[0].equals(jugadors.get(4))) {
                partidesGanades[4]++;
            } else if (partides.get(i)[0].equals(jugadors.get(5))) {
                partidesGanades[5]++;
            } else if (partides.get(i)[0].equals(jugadors.get(6))) {
                partidesGanades[6]++;
            } else if (partides.get(i)[0].equals(jugadors.get(7))) {
                partidesGanades[7]++;
            } else {

            }
            
        }
        
        for (int i = 0; i < partidesGanades.length; i++) {
            System.out.println(jugadors.get(i) + " ha guanyat " + partidesGanades[i] + " partides.");
        }

        sc.close();
    }
}