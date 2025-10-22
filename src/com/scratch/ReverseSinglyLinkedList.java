package com.scratch;

public class ReverseSinglyLinkedList {
	


	public static void main(String[] args) {
		SinglyLinkedList alinkedlist = new SinglyLinkedList();
		alinkedlist.insert(1);
		alinkedlist.insert(2);
		alinkedlist.insert(3);
		alinkedlist.insert(4);
		alinkedlist.insert(5);
		
		ReverseSinglyLinkedList reverseLinkedList = new ReverseSinglyLinkedList();
		SinglyLinkedList reversedLinkedList = reverseLinkedList.reverse(alinkedlist);
		
		System.out.println(reversedLinkedList);	
	}

	private SinglyLinkedList reverse(SinglyLinkedList list) {
		SinglyLinkedList reversedList = new SinglyLinkedList();
		reverseNodes(list.head, reversedList);
		return reversedList;
	}

	private void reverseNodes(Node head, SinglyLinkedList reversedList) {
		if (head.next == null) {
			reversedList.insert(head.data);
		} else {
			reverseNodes(head.next, reversedList);
			reversedList.insert(head.data);
		}
	}
}
