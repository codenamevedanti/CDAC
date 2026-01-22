
//create an array of size n. use it as a circular queue.
	//Keep an accepting number from user till user enters number -1. store these numbers in
	//circular queue. if queue is full then remove one number from front end and then add new
	//number. Display how many numbers are removed from the queue till user enters -1.package com.demo.queue;

	package com.demo.queue;
		public class MyCircularQueue {
		    int arr[];
		    int front;
		    int rear;
		    int count;    // number of elements currently in queue

		    public MyCircularQueue() {
		        arr = new int[10];
		        front = -1;
		        rear = -1;
		        count = 0;
		    }

		    public MyCircularQueue(int size) {
		        arr = new int[size];
		        front = -1;
		        rear = -1;
		        count = 0;
		    }

		    public boolean isEmpty() {
		        return count == 0;   
		    }

		    public boolean isFull() {
		        return count == arr.length; 
		    }

		    public boolean enQueue(int num) {
		        if (isFull()) {
		            return false;
		        }
		        // first element insertion
		        if (count == 0) {
		            front = 0;
		            rear = 0;
		            arr[rear] = num;
		        } else {
		            rear = (rear + 1) % arr.length;
		            arr[rear] = num;
		        }
		        count++;
		        return true;
		    }

		    public int dequeue() {
		        if (isEmpty()) {
		            return -1; // indicate empty
		        }
		        int val = arr[front];
		        if (count == 1) { // queue will become empty
		            front = -1;
		            rear = -1;
		        } else {
		            front = (front + 1) % arr.length;
		        }
		        count--;
		        return val;
		    }

		    // helper to view current queue contents (optional)
		    public void printQueue() {
		        if (isEmpty()) {
		            System.out.println("Queue is empty.");
		            return;
		        }
		        System.out.print("Queue contents: ");
		        int i = front;
		        for (int c = 0; c < count; c++) {
		            System.out.print(arr[i] + (c < count-1 ? " <- " : ""));
		            i = (i + 1) % arr.length;
		        }
		        System.out.println();
		    }
		}
