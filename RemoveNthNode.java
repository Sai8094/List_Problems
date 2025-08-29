package com.list;

import java.util.LinkedList;

public class RemoveNthNode {

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        removeNthFromEnd(list, 2);
        System.out.println(list); 
    }

    public static void removeNthFromEnd(LinkedList<Integer> list, int n) {
        int index = list.size() - n;
        if (index >= 0 && index < list.size()) {
            list.remove(index);
        }
    }
}
