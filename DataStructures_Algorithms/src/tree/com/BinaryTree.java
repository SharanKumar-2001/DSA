package tree.com;

import java.util.Scanner;

public class BinaryTree {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BinaryTree bt = new BinaryTree();
		bt.populate(sc);
//		bt.display();
		bt.prettyDisplay();
		
		

	}

	// Display in good manner
	public void prettyDisplay() {
		prettyDisplay(root, 0);
	}

	private void prettyDisplay(Node node, int level) {
		if (node == null) {
			return;
		}
		prettyDisplay(node.right, level + 1);
		
		if (level != 0) {
			for (int i = 0; i < level - 1; i++) {
				System.out.print("|\t\t");
			}
			System.out.println("|------->" + node.data);
		} else {
			System.out.println(node.data);
		}
		prettyDisplay(node.left, level + 1);

	}

	public void display() {
		display(root, "");

	}

	private void display(Node node, String indent) {

		if (node == null) {
			return;
		}

		System.out.println(indent + node.data);
		display(node.left, indent + "\t");
		display(node.right, indent + "\t");

	}

	public BinaryTree() { // BT class Constructor

	}

	public static class Node {
		int data;
		Node left;
		Node right;

		public Node(int data) { // Node class constructor

			this.data = data;
		}

	}

	private Node root;

	// insert elements
	public void populate(Scanner sc) {
		System.out.println("Enter the root Node: ");
		int data = sc.nextInt();
		root = new Node(data);
		populate(sc, root);

	}

	private void populate(Scanner sc, Node node) {

		System.out.println("Do you want to enter left of " + node.data);
		boolean left = sc.nextBoolean();
		if (left) {
			System.out.println("Enter the value of the left of " + node.data);
			int data = sc.nextInt();
			node.left = new Node(data);
			populate(sc, node.left);

		}

		System.out.println("Do you want to enter right of " + node.data);
		boolean right = sc.nextBoolean();
		if (right) {
			System.out.println("Enter the value of the right of " + node.data);
			int data = sc.nextInt();
			node.right = new Node(data);
			populate(sc, node.right);

		}
	}

}
