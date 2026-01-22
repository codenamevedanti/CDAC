package com.demo.array;

public class MySortingArray {
	public static void insertionSort(char[]arr) {
		System.out.println("---Insertion Sort-----");
		for(int i=1;i<arr.length;i++) {
			char key=arr[i];
			int j=i-1;
			int shifts=0;
			
			while(j>=0 && arr[j]>key) {
				arr[j+1] =arr[j];
				j--;
				shifts++;
			}
			arr[j+1] =key;
			System.out.println("Iteration" + i+"->shifts" +shifts);
		}
	}
	
	public static void bubbleSort(char[]arr) {
		System.out.println("-----Bubble Sort-----");
		for(int i=0;i<arr.length-1;i++) {
			int swaps=0;
			
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					char temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					swaps++;
				}
			}
			System.out.println("Iteration" +(i+1)+"->Swaps"+swaps);
		}
	}
	
   public static void display(char [] arr) {
	   for (char c:arr) {
		   System.out.println(c+" ");
	   }
	   System.out.println();
   }

}
