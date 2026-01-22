package com.demo.tree;
	public class BinaryTree {

	    public static class Node {
	        public int data;
	        public Node left, right;

	        public Node(int data) {
	            this.data = data;
	            left = right = null;
	        }
	    }

	    private Node root;

	    public void insert(int data) {
	        root = insertRec(root, data);
	    }

	    private Node insertRec(Node root, int data) {
	        if (root == null)
	            return new Node(data);

	        if (data < root.data)
	            root.left = insertRec(root.left, data);
	        else
	            root.right = insertRec(root.right, data);

	        return root;
	    }

	    public void inorder() {
	        inorderRec(root);
	        System.out.println();
	    }

	    private void inorderRec(Node root) {
	        if (root != null) {
	            inorderRec(root.left);
	            System.out.print(root.data + " ");
	            inorderRec(root.right);
	        }
	    }

	    public boolean search(int key) {
	        return searchRec(root, key);
	    }

	    private boolean searchRec(Node root, int key) {
	        if (root == null)
	            return false;
	        if (root.data == key)
	            return true;

	        if (key < root.data)
	            return searchRec(root.left, key);
	        return searchRec(root.right, key);
	    }

	    public boolean isBST() {
	        return isBSTUtil(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
	    }

	    private boolean isBSTUtil(Node node, int min, int max) {
	        if (node == null)
	            return true;

	        if (node.data <= min || node.data >= max)
	            return false;

	        return isBSTUtil(node.left, min, node.data) &&
	               isBSTUtil(node.right, node.data, max);
	    }
	}


