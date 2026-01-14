package es2;

import java.util.*;

public class es2 {
    public static void main(String[] args) {
        System.out.println("Quanti numeri vuoi generare?");

        Scanner scn = new Scanner(System.in);

        int num = Integer.parseInt(scn.nextLine());

        List<Integer> numbList = RandomArray(num);

        System.out.println("La lista è: " + numbList);

        List<Integer> numbAndReversedList = ReverseNumbList(numbList);

        PariDispari(numbAndReversedList, true);
    }

    public static List<Integer> RandomArray(int repeat) {
        List<Integer> numbList = new ArrayList<>();
        for (int i = 0; i < repeat; i++) {
            int random = (int) (Math.random() * 101);
            numbList.add(random);
        }
        Collections.sort(numbList);
//        System.out.println(numbList);
        return numbList;
    }

    public static List<Integer> ReverseNumbList(List<Integer> intList) {

        List<Integer> reverseList = new ArrayList<>();
//        Collections.reverse(reverseList);
        System.out.println(intList + "" + reverseList);

        // Ottieni l'revIterator
        Iterator<Integer> iterator = intList.iterator();

        // Creo una nuova lista ed aggiungo gli elementi della lista originale
        while (iterator.hasNext()) {
            int elemento = iterator.next();
            reverseList.add(elemento);
        }

        Collections.reverse(reverseList);
        Iterator<Integer> revIterator = reverseList.iterator();

        while (revIterator.hasNext()) {
            int elemento = revIterator.next();
            intList.add(elemento);
            System.out.println(elemento);
        }

        System.out.println(intList + " fatto!");
        return intList;
    }

    public static List<Integer> PariDispari(List intList, boolean evenOdd) {

        Iterator<Integer> iterator = intList.iterator();

        while (iterator.hasNext()) {

            List<Integer> pariDispariList = new ArrayList<>();
            int elemento = iterator.next();
            int index = intList.indexOf(elemento);

            if (evenOdd && index % 2 == 0) {
                pariDispariList.add((Integer) intList.get(index));
                System.out.println("index: " + index + "element: " + elemento);
            } else {
                pariDispariList.add((Integer) intList.get(index));
            }
            System.out.println(elemento);
        }
        System.out.println(intList);

        return intList;
    }

}
