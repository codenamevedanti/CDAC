package com.demo.test;

import java.util.Scanner;

import com.demo.linkedlist.MySinglyCircularLinkedList;

public class CircularLinkedListTest {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		MySinglyCircularLinkedList clist=new MySinglyCircularLinkedList();
		
		while(true) {
			System.out.println("1.Add Before head \n 2.Add at End.\n 3.Add at Position");
			System.out.println("\n4.display the data");
			System.out.println("\n5.Exit");
			System.out.print("\nEnter your choice: ");
			
			int choice =sc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter the number:");
				int num1=sc.nextInt();
				clist.addatBeforeHead(num1);
				break;
				
				
			case 2:
				System.out.println("Enter the number:");
				int num2=sc.nextInt();
				clist.addatEnd(num2);
				break;
				
			case 3:
				System.out.println("Enter the position:");
				int n1=sc.nextInt();
				System.out.println("Enter the number:");
				int n2=sc.nextInt();
				clist.addatPosition(n1, n2);
				break;
				
			case 4:
				clist.display();
				break;
				
			case 5:
				System.out.println("Exit");
				sc.close();
				return;
				
			default:
				System.out.println("Invalid choice");
						
			}
			
		}
	}

}
