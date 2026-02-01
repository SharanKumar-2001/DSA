package queue.com;

public class Running {
	int size;
	public static void main(String[] args) {
		Queue q = new Queue();
		

		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.enqueue(40);
		q.enqueue(50);
		
		System.out.println(q.isEmpty());
		System.out.println(q.isFull());
		System.out.println(q.getSize());
        q.show();

		
		

	
		System.out.println();
	

	}
}
