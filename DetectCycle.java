package com.list;

import java.util.LinkedList;

public class DetectCycle {
	public static boolean hasCycle(LinkedList<Integer> list) {
		LinkedList<Integer> visited = new LinkedList<>();
		for (Integer value : list) {
			if (visited.contains(value)) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		LinkedList<Integer> list = new LinkedList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);

		System.out.println("Has Cycle? " + hasCycle(list));
	}
}
