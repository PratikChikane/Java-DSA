package com.demo.stacksandQueues.test;

import com.demo.stacksandQueues.MyQueueList;

public class TestQueueList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		MyQueueList qlist=new MyQueueList();
		qlist.enQueue(12);
		qlist.enQueue(34);
		qlist.enQueue(3);
		qlist.enQueue(5);
		qlist.enQueue(16);
		System.out.println(qlist.deQueue());
		System.out.println(qlist.deQueue()); 
		System.out.println(qlist.deQueue());
		System.out.println(qlist.deQueue());
		System.out.println(qlist.deQueue());
		System.out.println(qlist.deQueue());//queue is empty

	}
	}

