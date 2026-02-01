package CustomQueue;

import java.util.Arrays;

public class Custom_Queue {

	int[] data;
	private static final int defaultsize = 10;

	int end = 0;

	public Custom_Queue() {
		this(defaultsize);

	}

	public Custom_Queue(int size) {
		this.data=new int[size];

	}
	
	
	// methods
	public boolean isFull() {
		return end==data.length;
	}
	
	public boolean isEmpty() {
		return end==0;
	}
	public void show() {
		System.out.println(Arrays.toString(data));
	}
	
	public boolean insert(int item) {
		if(isFull()) {
			System.out.println("Queue is full");
			return false;
		}
		
		data[end]=item;
		end++;
		
		return true;
		
	}
	
	public int remove() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue is empty");
		}
		
		int removed=data[0];
		// shift the elements to left
		for(int i=1;i<end;i++) {
			data[i-1]=data[i];
			
		}
		data[end-1]=0;
		end--;
		return removed;
	}
	
	public int front() throws Exception {
		if(isEmpty()) {
			throw new Exception("Queue is empty");
		}
		
		return data[0];
		
	}
	
	public void display() {
		for(int i=0;i<end;i++) {
			System.out.print(data[i]+"<-");
		}
		System.out.println("END");
	}

}
