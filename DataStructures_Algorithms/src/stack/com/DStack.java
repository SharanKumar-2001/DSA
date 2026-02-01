package stack.com;

public class DStack {

	int capacity = 2;
	int a[] = new int[capacity];

	int index = 0;

	public void push(int data) {
		if (index == capacity)
			expand();

		a[index] = data;
		index++;

	}

	private void expand() {
		int length = size();
		int newStack[] = new int[capacity * 2];
		System.arraycopy(a, 0, newStack, 0, length);
		
		a = newStack;
		capacity = capacity * 2;

	}

	public int pop() {
		int data = 0;
		if (empty()) {
			System.out.println("Stack is empty");
		} else {
			index--;
			data = a[index];
			a[index] = 0;
			shrink();

		}

		return data;
	}

	private void shrink() {

		int length = size();
		if (length <= (capacity / 2) / 2)
			capacity = capacity / 2;

		int[] newStack = new int[capacity];
		System.arraycopy(a, 0, newStack, 0, length);
		a = newStack;

	}

	public int peek() {
		int data;
		data = a[index - 1];

		return data;
	}

	public void IsEmpty() {
		if (a != null) {
			System.out.println("Stack is not empty");
		} else {
			System.out.println("Stack is empty");
		}

	}

	public boolean empty() {

		return index <= 0;

	}

	public int size() {
		return index;
	}

	public void show() {
		for (int temp : a) {
			System.out.print(" " + temp);
		}
		System.out.println();

	}

}
