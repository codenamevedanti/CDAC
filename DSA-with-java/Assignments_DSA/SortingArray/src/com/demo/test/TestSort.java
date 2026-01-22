package com.demo.test;

import java.util.Scanner;

import com.demo.array.MySortingArray;

public class TestSort {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		MySortingArray ob=new MySortingArray();
		System.out.println("Enter the size of the array:");
		int n=sc.nextInt();
		char[] arr=new char[n];
		
		System.out.println("Enter" +n+"characters:");
		for(int i=0;i<n;i++) {
			arr[i]=sc.next().charAt(0);
		}
		
		System.out.println("\nChoose Sorting method:");
		System.out.println("\n 1.Bubble sort \n2.Insertion Sort");
		System.out.println("Choose your choce:");
		
		int choice=sc.nextInt();
		switch(choice) {
		case 1:
			ob.insertionSort(arr);
			
			break;
			
		case 2:
			ob.bubbleSort(arr);
            break;
            
        default:
        	System.out.println("Invalid choice:");
        	return;
		}
		
		System.out.println("\n Sorted Array:");
		ob.display(arr);

	}

}
