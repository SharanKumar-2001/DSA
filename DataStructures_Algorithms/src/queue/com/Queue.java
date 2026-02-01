package queue.com;

public class Queue {

	int[] que = new int[5];
	int size;
	int front;
	int rear;

	public void enqueue(int data) {
		if (!isFull()) {
			que[rear] = data;
			rear++;
			size++;
		} else {
			System.out.println("Queue is Full");
		}
	}

	public void dequeue() {
		if (!isEmpty()) {

			que[front % 5] = 0;
			front++;
			size--;

		} else {
			System.out.println("Queue is Empty");
		}

	}

	public boolean isFull() {
		return getSize() == que.length;
	}

	public boolean isEmpty() {
		return getSize() == 0;
	}

	public int getSize() {
		return size;
	}

	public void show() {
		System.out.print("Elements in Queue: ");
		for (int i = 0; i < size; i++) {
			System.out.print(que[i]+" ");
//			System.out.print(que[(front + i)%5] + " ");
		}
		System.out.println();
	}

}
