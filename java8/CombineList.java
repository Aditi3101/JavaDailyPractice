package java8;

import java.util.ArrayList;

public class CombineList {
    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(40);
        list2.add(50);
        list2.add(60);

        ArrayList<Integer> singleList = new ArrayList<>();

        singleList.addAll(list1);
        singleList.addAll(list2);

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);
        System.out.println("Single List: " + singleList);
    }
}