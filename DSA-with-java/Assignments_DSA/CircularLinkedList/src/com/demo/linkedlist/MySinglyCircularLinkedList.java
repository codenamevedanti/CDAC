//create a circular linked list. Write function to add a number in the linked list. ask user 
//whether to add before head, at the end or at the particular position and then add the 
//number accordingly. 


package com.demo.linkedlist;

public class MySinglyCircularLinkedList {
	private  Node head=null;
	class Node{
		int data;
		Node next;
		
		public Node(int data) {
			this.data = data;
			next = null;
		}
		
		
	}
	
	
	
	//add before head	
	public void addatBeforeHead(int num) {
		Node newNode=new Node(num);
		
		if(head==null) {
			head=newNode;
			newNode.next=newNode;
		}
		else {
			Node temp=head;
			
			while(temp.next!=head) {
				temp=temp.next;
			}
			
			newNode.next=head;
			temp.next=newNode;
			head=newNode;
			
		}
		
	}
	
	
	//add at end
	public void addatEnd(int num) {
		Node newNode=new Node(num);
		
		if(head == null) {
			head=newNode;
			newNode.next=newNode;
		}else {
			Node temp=head;
			while(temp.next!=head) {
				temp=temp.next;
			}
			
			temp.next=newNode;
			newNode.next=head;
		}	
	}
	
	//add at given position
	public void addatPosition(int num,int pos) {
		if(pos == 1) {
			addatBeforeHead(num);
			return;
		}
		
		Node newNode=new Node(num);
		Node temp=head;
		
		int count=1;
		
		while(count<pos-1 && temp.next != head) {
			temp=temp.next;
			count++;
		}
		newNode.next=temp.next;
		temp.next=newNode;
	}
	
	
	//display Circular list
	public void display() {
		System.out.println("--------------------------------------------------------");
		if(head == null) {
			System.out.println("The list is empty.");
			return;
		}
		
		Node temp=head;
		System.out.println("Circular linked list:");
		
		do {
			System.out.print(temp.data + "->");
			temp=temp.next;
			
		}
		while(temp!=head);
		
		System.out.println("Back to head.");
		System.out.println("-------------------------------------------------------------------");
		
	}
	
	
	

}
