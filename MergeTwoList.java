package com.list;

import java.util.Collections;
import java.util.LinkedList;

public class MergeTwoList {
	public static void main(String[] args) {
		LinkedList<Integer> list1 = new LinkedList<>();
		list1.add(1);
		list1.add(4);
		list1.add(7);
		list1.add(12);
		
		LinkedList<Integer> list2 = new LinkedList<>();
		list2.add(2);
		list2.add(5);
		list2.add(8);
		list2.add(16);
		System.out.println(merge(list1, list2)); 
	}

	public static LinkedList<Integer> merge(LinkedList<Integer> list1, LinkedList<Integer> list2) {
		LinkedList<Integer> merged = new LinkedList<>(list1);
		merged.addAll(list2);
		Collections.sort(merged);
		return merged;
	}
}
