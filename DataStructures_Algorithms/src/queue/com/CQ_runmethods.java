package queue.com;

public class CQ_runmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circular_Queue cq=new Circular_Queue();
		
		cq.enqueue(10);
		cq.enqueue(20);
		cq.enqueue(30);
		cq.enqueue(40);
		cq.enqueue(50);
	    cq.show();
	    cq.dequeue();  //remove 10
	
	    
	    cq.enqueue(60); // add 60 at front
		
	    cq.show();
	    cq.dequeue();//remove 60
	    cq.dequeue();//remove 20
	    cq.dequeue();//remove 30
	    cq.dequeue();//remove 40
	    cq.dequeue();//remove 50
	    cq.dequeue();//underflow
	    cq.show();

		

	}

}
