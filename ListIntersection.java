package com.list;

import java.util.LinkedList;
import java.util.List;

public class ListIntersection {

    public static void main(String[] args) {
        LinkedList<Integer> list1 = new LinkedList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(5);

        LinkedList<Integer> list2 = new LinkedList<>();
        list2.add(1);
        list2.add(8);
        list2.add(3);
        list2.add(5);

        System.out.println(getIntersection(list1, list2));
    }

    public static List<Integer> getIntersection(LinkedList<Integer> list1, LinkedList<Integer> list2) {
        LinkedList<Integer> intersection = new LinkedList<>(list1);
        intersection.retainAll(list2); 
        return intersection;
    }
}
