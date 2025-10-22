package com.scratch;

public class MergeSortedLinkedLists {
	public static void main(String[] args) {
		SinglyLinkedList list1 = new SinglyLinkedList();
        list1.insert(1);
        list1.insert(2);
        list1.insert(4);
        list1.insert(5);
        list1.insert(7);
        list1.insert(9);
        
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.insert(1);
        list2.insert(3);
        list2.insert(4);
        list2.insert(5);
        list2.insert(6);
        
        MergeSortedLinkedLists mergeSortedLinkedLists = new MergeSortedLinkedLists();
        SinglyLinkedList mergedList = mergeSortedLinkedLists.merge(list1, list2);
        
        System.out.println(mergedList);
	}

	private SinglyLinkedList merge(SinglyLinkedList list1, SinglyLinkedList list2) {
		SinglyLinkedList merged = new SinglyLinkedList();
		
		Node head1 = list1.head;
		Node head2 = list2.head;

		
			
		while(head1 != null && head2 != null) {
			
			int d1 = head1.data;
			int d2 = head2.data;
		
			if(d1 < d2) { //insert smaller value first
				merged.insert(d1);
				head1 = head1.next;
				
			} else if(d2 < d1) {
				merged.insert(d2);
				head2 = head2.next;
				
			} else { //they are equal insert both
				merged.insert(d1);
				merged.insert(d2);
				
				head1 = head1.next;
				head2 = head2.next;
			}
		}
		
		while(head1 != null) {
			int d1 = head1.data;
			merged.insert(d1);
			head1 = head1.next;
		}
		
		while(head2 != null) {
			int d2 = head2.data;
			merged.insert(d2);
			head2 = head2.next;
		}
		
		return merged;
	}


}
