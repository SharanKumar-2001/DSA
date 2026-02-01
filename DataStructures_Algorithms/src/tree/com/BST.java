package tree.com;

public class BST {
	public static void main(String[] args) {
		BST b = new BST();
		int[] nums = { 15, 8, 6, 5, 10, 20, 25, 30, 40 };
		b.populate(nums);
		b.display();

//		int[] nums = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
//		b.populateSortedArray(nums);
//		b.display();

//		b.Inorder();
//		b.preorder();
//		b.postorder();

	}

	private Node root;

	public class Node {
		int value;
		int height;
		Node left;
		Node right;

		// constructor for Node class
		public Node(int value) {

			this.value = value;
		}

		// get method
		public int getValue() {
			return value;
		}

	}

	// Default constructor for BST class
	public BST() {

	}

	public boolean isEmpty() {
		return root == null;
	}

	// This method is used for insert data, when the data is sorted. And it follows
	// the same insertion method
	public void populateSortedArray(int[] nums) {
		populateSortedArray(nums, 0, nums.length);
	}

	private void populateSortedArray(int[] nums, int start, int end) {
		if (start >= end) {
			return;
		}
		int mid = (start + end) / 2;
		this.insert(nums[mid]);
		populateSortedArray(nums, start, mid);
		populateSortedArray(nums, mid + 1, end);

	}

//	get the items from an array
	public void populate(int[] nums) {
		for (int i = 0; i < nums.length; i++) {
			this.insert(nums[i]);
		}
	}

	// This method is used for insert data.
	public void insert(int value) {
		root = insert(value, root);
	}

	private Node insert(int value, Node node) {
		if (node == null) {
			node = new Node(value);
			return node;
		}
		if (value < node.value) {
			node.left = insert(value, node.left);
		}

		if (value > node.value) {
			node.right = insert(value, node.right);
		}

		node.height = Math.max(height(node.left), height(node.right)) + 1;
		return node;
	}

	// this method give the height of the tree

	public int height(Node node) {
		if (node == null) {
			return -1;
		}
		return node.height;
	}

	// it checks the tree is balanced or not
	public boolean balanced() {
		return balanced(root);
	}

	private boolean balanced(Node node) {
		if (node == null) {
			return true;
		}
		return Math.abs(height(node.left) - height(node.right)) <= 1 && balanced(node.left) && balanced(node.right);

	}

	// Display function

	public void display() {
		display(root, "Root Node: ");
	}

	private void display(Node node, String details) {
		if (node == null) {
			return;
		}
		System.out.println(details + node.getValue());
		display(node.left, "Left child of " + node.getValue() + ":");
		display(node.right, "right child of " + node.getValue() + ":");
	}

	// types of traversals

	public void Inorder() {
		Inorder(root);
	}

	private void Inorder(Node node) {
		if (node == null) {
			return;
		}

		Inorder(node.left);
		System.out.println(node.value + "");
		Inorder(node.right);

	}

	public void preorder() {
		preorder(root);
	}

	private void preorder(Node node) {
		if (node == null) {
			return;
		}
		System.out.println(node.value + "");
		preorder(node.left);
		preorder(node.right);

	}

	public void postorder() {
		postorder(root);
	}

	private void postorder(Node node) {
		if (node == null) {
			return;
		}

		postorder(node.left);
		postorder(node.right);
		System.out.println(node.value + "");

	}

}
