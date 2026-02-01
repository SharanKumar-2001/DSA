package queue.com;

public class Circular_Queue {

	int[] array = new int[5];

	int front;
	int rear;
	int size;

	public void enqueue(int data) {
		if (!isFull()) {
			array[(rear) % 5] = data;
			rear++;
			size++;
		} else {
			System.out.println("Cicular queue is overflow");
		}

	}
	
	public void dequeue() {
		if(!isEmpty()) {
			array[front%5]=0;
			front++;
			size--;
			
		}
		else {
			System.out.println("Circular queue is underflow");
		}
		
	}

	public int size() {
		return size;
	}

	public boolean isFull() {
		return size() == array.length;
	}

	public boolean isEmpty() {
		return size() == 0;
	}

	public void show() {
		System.out.print("Elements in Circular queue: ");
		for (int i = 0; i < size; i++) {
			System.out.print(" " + array[(front + i) % 5]);
		}
		System.out.println();

		System.out.print("The circular queue array is:" + "[");
		for (int temp : array) {

			System.out.print(temp + " ");
		}
		System.out.print("]");
		System.out.println();

	}

}
