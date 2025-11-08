package com.demo.linkedlists;

public class DoublyLinkedLists {
	
	Node head;
	class Node{
		int data;
		Node prev, next;
		
		public Node(int data) {
			this.data = data;
			prev = null;
			next = null;
		}
	}
	public DoublyLinkedLists() {
		head = null;
	}
	public void addByValue(int val,int num) {
		Node newNode = new Node(val);
		Node temp = head;
		while(temp!=null && temp.data!=num) {
			temp = temp.next;
		}
		if(temp!=null) {
			newNode.next = temp.next;
			temp.next = newNode;
		}else {
			System.out.println(num +" not found");
		}
		
		
	}
	public void addByPosition(int pos, int val) {
		Node newNode= new Node(val);
		if(pos==1) {
			newNode.next = head;
			if(head!=null) {
				head.prev= newNode;
				head = newNode;
			}else {
				//add in between
				//add at the end
				
				Node temp = head;
				for(int i=0; temp!=null && i<=pos-2; i++) {
					temp = temp.next;
				}
				if(temp!=null) {
					newNode.next = temp.next;
					newNode.prev = temp;
					temp.next = newNode;
					if(newNode.next !=null) {
						newNode.next.prev= newNode;
					}
				}else {
					//given position is beyond the limit
					System.out.println(pos+" is beyong the limit");
				}
	
			}
			
		}
	}
	public void deleteByPosition(int pos) {
		if(head ==null) {
			return;
		}
		Node temp = head;
		//delete at node
		if(pos==1) {
			head = temp.next;
			if(head!=null) {
				head.prev = null;
			}
			temp.next = null;
			return;
		}
		
		//traverse to node at position
		for(int i = 1; temp!=null && i<pos; i++) {
			temp = temp.next;
		}
		
		//if position is beyond list length
		
		if(temp==null) {
			System.out.println(pos+" is beyond limit");
			return;
		}
		
		//unlink the node
		if(temp.next!=null) {
			temp.next.prev = temp.prev;
		}
		if(temp.prev!=null) {
			temp.prev.next= temp.next;
		}
		
		temp.next = null;
		temp.prev = null;
		
	}
	
	
	public void deleteByValue(int val) {
		//value is at head node
		
		Node temp = head;
		if(head.data==val) {
			head.next.prev= null;
			head = temp.next;
			temp.next = null;
			
		}else {
			while(temp!=null && temp.data!=val) {
				temp= temp.next;
			}
			if(temp!=null) {
				temp.prev.next =temp.next;
				if(temp.next!=null) {
					temp.next.prev = temp.prev;
					temp.next=null;
				}
				temp.prev = null;
			}else {
				System.out.println(val+"not found");
			}
		}
	}
	
	public void addNode(int val) {
		Node newNode = new Node(val);
		//if list is empty add at the end
		if(head==null) {
			head = newNode;
		}else {
			Node temp = head;
			//place temp at the last node
			while(temp.next!=null) {
				temp = temp.next;
			}
			newNode.prev = temp;
			temp.next = newNode;				
		}
	}
	public void displayData() {
		Node temp=head;
		while(temp!=null) {
			System.out.println(temp.data+"----->");
			temp=temp.next;
		}
		System.out.println("null");
		
	}
	
	

}
