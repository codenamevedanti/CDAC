package com.demo.test;

import java.util.Scanner;

import com.demo.queue.MyCircularQueue;

public class CircularQueueTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of circular queue: ");
        int n = sc.nextInt();

        MyCircularQueue q = new MyCircularQueue(n);
        int removedCount = 0;

        while (true) {
            System.out.print("Enter number (-1 to stop): ");
            int num = sc.nextInt();
            if (num == -1) break;

            if (q.isFull()) {
                int removed = q.dequeue(); // remove oldest
                removedCount++;
                // optional: show removed element
                System.out.println("Queue full — removed from front: " + removed);
            }

            boolean ok = q.enQueue(num);
            if (ok) {
                System.out.println("Added: " + num);
            } else {
                // this branch shouldn't happen because we removed above if full,
                // but keep it defensive
                System.out.println("Could not add: " + num);
            }

            // optional: show queue after each operation
            q.printQueue();
        }

        System.out.println("\nTotal numbers removed from queue = " + removedCount);
        sc.close();
    }
}
