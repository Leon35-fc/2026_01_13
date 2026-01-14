package es1;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class es1 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Digita un numero.");
        String num = scn.nextLine();

//        while (true) {
            try {
                Integer.parseInt(num);
            } catch (NumberFormatException exception) {
                System.out.println("ATTENZIONE! Hai digitato delle lettere, non un numero.");
            }
//        }

        System.out.println("Digita " + num + " parole.");

        Set<String> pDistinte = new HashSet<>();
        Set<String> pDuplicate = new HashSet<>();

            for(int i = 0; i < Integer.parseInt(num); i++){
                String parola = scn.nextLine();
                System.out.println("Inserisci una parola. [" + (i + 1) + "/" + num + "]" );

                if(!pDistinte.add(parola)){
                    pDuplicate.add(parola);
                }
            }
                System.out.println("Le parole distinte sono: " + pDistinte.toArray().length);
                System.out.println(pDistinte);
                System.out.println(pDuplicate);

    }
}
