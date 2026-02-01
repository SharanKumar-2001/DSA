package CircularLinkedList;

public class Main {

	public static void main(String[] args) {
		
		CLL list=new CLL();
		
		list.insert(10);
		list.insert(20);
		list.insert(30);
		
		list.insertAtFirst(5);
		
		list.display();
		
		list.deleteTheItem(20);
		list.display();
		
		

	}

}
