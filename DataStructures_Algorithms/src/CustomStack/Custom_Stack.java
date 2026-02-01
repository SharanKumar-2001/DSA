package CustomStack;

import java.util.Arrays;

public class Custom_Stack {

	int[] data;
	
	private static final int defaul_size = 10;

	int ptr = -1; // starting point of index

	// constructors
	public Custom_Stack() {
		this(defaul_size); // calling the another constructor with default size

	}

	public Custom_Stack(int size) { // user give the size here
		this.data = new int[size];
	}

	// push method

	public boolean push(int item) {
		if (isFull()) {
			System.out.println("Stack is OverFlowed");
			return false;
		}

		ptr++;
		data[ptr] = item;
		return true;

	}

//return is Full or not
	public boolean isFull() {

		return ptr == data.length - 1;
	
	}

	// return is empty or not
	public boolean isEmpty() {
		return ptr == -1;
	}

	// pop--> removes the last element
	public int pop() throws Exception {
		if (isEmpty()) {
//			System.out.println("Stack is under flowed");
//			return 0;
//			or
			throw new Exception("Cannot pop from an empty stack !!");
		}
		int removed = data[ptr];
		ptr--;
		return removed;
	}

	// peek--> it gives the last element

	public int peek() throws Exception {
		if (isEmpty()) {
			throw new Exception("We cannot peek the element from emty stack!!");
		}
		return data[ptr];
	}
	
	
	public int size() {
		return ptr+1;
	}
	public void show() {
		System.out.println(Arrays.toString(data));
	}

}
