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

        List<Integer> reverseList = new ArrayList<>(intList);
//        Collections.reverse(reverseList);


        System.out.println(intList + "" + reverseList);

        Collections.reverse(reverseList);


        List<Integer> sumList = new ArrayList<>(intList);

        sumList.addAll(reverseList);
        System.out.println("sumList" + sumList);

        
        Iterator<Integer> sumIterator = sumList.iterator();
        int listSize = sumList.size() - 1;
        while (sumIterator.hasNext()) {
            int elemento = sumIterator.next();

            System.out.println(sumList.indexOf(elemento) + "---" + elemento);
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
                System.out.println("index: " + index + "\nelement: " + elemento);
            } else if (!evenOdd && index % 2 == 1) {
                pariDispariList.add((Integer) intList.get(index));
                System.out.println("index: " + index + "\nelement: " + elemento);
            }
            System.out.println(elemento);
        }
        System.out.println(intList);

        return intList;
    }

}
