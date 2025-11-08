package com.demo.test;

import com.demo.linkedlists.DoublyLinkedLists;

public class TestDoublyLinkedLists {

	public static void main(String[] args) {
		
	

		DoublyLinkedLists dlist=new DoublyLinkedLists();
		dlist.addNode(12);
		dlist.displayData();
		dlist.addNode(15);
		dlist.displayData();
		dlist.addNode(13);
		dlist.displayData();
		dlist.addByPosition(1,  100);
		dlist.addByPosition(1,  200);
		dlist.addByPosition(1,  300);
		dlist.addByPosition(1, 400);
		dlist.displayData();
		dlist.deleteByPosition(1);
		dlist.displayData();
	}

}
