package CircularQueue;

public class circular_queue {
	protected int[] data;
	private static final int defaultsize = 10;
	protected int end = 0;
	protected int front = 0;
	int size = 0;

	public circular_queue() {
		this(defaultsize);
	}

	public circular_queue(int size) {
		this.data = new int[size];
	}

	public boolean isFull() {
		return end == data.length;
	}

	public boolean isEmpty() {
		return size==0;
	}

	public boolean insert(int item) {
		if(isFull()) {
			return false;
		}

		data[end++] = item;    
		end=end % data.length;
		size++;
		
		//or
//		data[end%data.length]=item;
//		end++;
//		size++;
	

		return true;
	}

	public int remove() throws Exception {
		if (isEmpty()) {
			throw new Exception("Circular Queue is empty!!");
		}

		int removed = data[front++];
		front = front % data.length;
		size--;

		return removed;

	}
//
//	public void display() {
//		for (int i = 0; i < data.length; i++) {
//			System.out.print(data[i] + " ");
//		}
//		System.out.println();
//	}
	
	public void display() {
		int i=front;
		do {
			System.out.print(data[i]+"->");
			i++;
			i=i%data.length;
			
		}while(i!=end);
		System.out.println("END");
	}

}
