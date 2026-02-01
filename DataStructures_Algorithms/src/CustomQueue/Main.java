package CustomQueue;

public class Main {
	public static void main(String[] args) throws Exception {
//		Custom_Queue cq=new Custom_Queue();  //we are taking here default size
		Custom_Queue cq=new Custom_Queue(5);  //here we are giving the size in object creation 
		
		cq.insert(10);
		cq.insert(20);
		cq.insert(30);
		cq.insert(40);
		cq.insert(50);
		
		
		cq.display();
	}

}
