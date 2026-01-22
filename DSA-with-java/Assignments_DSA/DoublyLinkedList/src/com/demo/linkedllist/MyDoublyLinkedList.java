// create and display a doubly linked list. accept a position from user and display it in reverse 
//order from that position. if the position is > size of linked list the display message wrong position. 


package com.demo.linkedllist;

//import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

public class MyDoublyLinkedList {
    private Node head;
  
    public class Node{
	   int data;
	   Node next;
	   Node prev;
	   
	   public Node(int data) {
		this.data = data;
	   }
   }
   
   //add node at end
   public void addatEnd(int data) {
	   Node newNode=new Node(data);
	   
	   if(head==null) {
		   head=newNode;
		   return;   
	   }
	   
	   Node temp=head;
	   while(temp.next!=null) {
		   temp=temp.next;
	   }
	   temp.next=newNode;
	   newNode.prev=temp;
   }
   
   //get node at given position
    public Node getNodeAt(int pos) {
    	Node temp=head;
    	int count=1;
    	
    	while(temp!=null) {
    		if(count == pos) {
    			return temp;		
    		}temp=temp.next;
			count++;
    	}
		return null;
    }
    
    
    //print reverse from given node
    public void reverseNode(Node node) {
    	
    System.out.println("Reverse from the position:");
    while(node!= null) {
    	System.out.print(node.data + "-->");
    	node=node.prev;
    }
    System.out.println();
    }
    
    
    public void display() {
    	Node temp=head;
    	System.out.println("List:");
    	while(temp!=null) {
    		System.out.print(temp.data+"--> ");
    		temp=temp.next;
    	}
    	System.out.println();
    }
   
    
    //delete from position
    public void deletePos(int pos) {
    	Node newNode=new Node(pos);
    	
    	if(pos<=0) {
    		System.out.println("Invalid Position.");
    	}
    	
    	if(head == null) {
    		System.out.println("The list is empty.");
    	}
    	
    	//delet first
    	if(pos ==1) {
    		
    	}
    }
   
   
   
   
}
