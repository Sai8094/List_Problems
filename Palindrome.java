package com.list;

import java.util.LinkedList;
import java.util.Collections;

public class Palindrome {
	public static void main(String[] args) {
		LinkedList<Integer> list = new LinkedList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(2);
		list.add(1);
		System.out.println(isPalindrome(list));
	}

	public static boolean isPalindrome(LinkedList<Integer> list) {
		LinkedList<Integer> reversed = new LinkedList<>(list);
		Collections.reverse(reversed);
		return list.equals(reversed);
	}
}
