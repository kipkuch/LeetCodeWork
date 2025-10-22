package com.scratch;

import java.util.LinkedList;

public class ReverseLinkedList {
	
	public LinkedList<Integer> reverse(LinkedList<Integer> head) {
		LinkedList<Integer> tail = new LinkedList<Integer>();

		for (int i = head.size() - 1; i >= 0; i--) {
			tail.add(head.get(i));
		}
		
		return tail;
		
	}

	public static void main(String[] args) {
		LinkedList<Integer> alinkedlist = new LinkedList<Integer>();
		alinkedlist.add(1);
		alinkedlist.add(2);
		alinkedlist.add(3);
		alinkedlist.add(4);
		alinkedlist.add(5);
		
		ReverseLinkedList reverseLinkedList = new ReverseLinkedList();
		LinkedList<Integer> reversedLinkedList = reverseLinkedList.reverse(alinkedlist);
		
		System.out.println(reversedLinkedList);
		
		
	}
}
