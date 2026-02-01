package stack.com;

public class Stack {

	int a[] = new int[5];
	
	int index = 0;

	public void push(int data) {
		if(index==5) {
			System.out.println("Stack is Full");
		}
		else {
			a[index] = data;
			index++;
		}
	}
	
	public int pop() {
		int data=0;
		if(index==0) {
			System.out.println("Stack is empty");
		}
		else {
			index--;
			data=a[index];
			a[index]=0;
			
		}
		
		
		return data;
	}
	
	public int peek() {
		int data;
		data=a[index-1];
		
		return data;
	}
	
	public void IsEmpty(){
		if(a !=null) {
			System.out.println("Stack is not empty");
		}
		else {
			System.out.println("Stack is empty");
		}
		
	}
	public boolean empty() {
		
		return index<=0;
		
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
