package com.demo.test;

import java.util.Scanner;

import com.demo.linkedllist.MyDoublyLinkedList;

public class TestDoublyLinkedList {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		MyDoublyLinkedList mlist=new MyDoublyLinkedList();
		
		System.out.println("Enter the number of elemets:");
		int n=sc.nextInt();
		
		//accept elements
		System.out.println("Enter" +n+"elemets");
		for(int i=0;i<n;i++) {
			mlist.addatEnd(sc.nextInt());
		}
		
		mlist.display();
		
		//accept position
		System.out.println("Enter position to reverse from:");
		int pos=sc.nextInt();
		
		//get node at position
		MyDoublyLinkedList.Node posNode=mlist.getNodeAt(pos);
		
		if(posNode == null) {
			System.out.println("Wrong position");
		}
		else {
			mlist.reverseNode(posNode);
		}
		
		sc.close();
	}

}
