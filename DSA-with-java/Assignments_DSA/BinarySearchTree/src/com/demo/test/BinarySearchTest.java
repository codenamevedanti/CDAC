package com.demo.test;

import java.util.Scanner;

import com.demo.tree.BinaryTree;

public class BinarySearchTest {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        BinaryTree bt = new BinaryTree();

	        int choice = 0;

	        do {
	            System.out.println("\n===== BINARY TREE MENU =====");
	            System.out.println("1. Insert Number");
	            System.out.println("2. Display Inorder Traversal");
	            System.out.println("3. Search Number");
	            System.out.println("4. Check if Tree is BST");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");
	            choice = sc.nextInt();
	            switch (choice) {

                case 1:
                    System.out.print("Enter number to insert: ");
                    int num = sc.nextInt();
                    bt.insert(num);
                    System.out.println("Inserted.");
                    break;

                case 2:
                    System.out.println("Inorder Traversal:");
                    bt.inorder();
                    break;

                case 3:
                    System.out.print("Enter number to search: ");
                    int key = sc.nextInt();
                    if (bt.search(key))
                        System.out.println(key + " found in tree.");
                    else
                        System.out.println(key + " NOT found in tree.");
                    break;
                case 4:
                    if (bt.isBST())
                        System.out.println("Tree IS a Binary Search Tree.");
                    else
                        System.out.println("Tree is NOT a Binary Search Tree.");
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);
    }

	}


