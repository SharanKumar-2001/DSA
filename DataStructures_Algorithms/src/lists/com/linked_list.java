package lists.com;

public class linked_list {

	Node head;

	public void insert(int data) {
		Node node = new Node();
		node.data = data;
		node.next = null;

		if (head == null) {
			head = node;
		} else {
			Node n = head;
			while (n.next != null) {
				n = n.next;
			}
			n.next = node;

		}

	}

	public void insertAtStart(int data) {
//		Node node = new Node();
//		node.data = data;
//		node.next = null;
//		node.next = head;
//		head = node;
		Node node=new Node();
		 
		 
		if(head == null) {
			node.data=data;
			node.next=null;
			node.next=head;
			head=node;
		}
		else {
			node.data=data;
			Node n1=head;
			while(n1.next !=null) {
				n1= n1.next;
			}
			n1.next=head;
			head=node;
		}

	}

	public void insertAtAnyWhere(int index, int data) {
		Node node = new Node();
		node.data = data;
		node.next = null;

		Node n = head;
		
		if(index >=index) {
			insert(data);
		}

		if (index == 0) {
			insertAtStart(data);
		}

		else {
			for (int i = 0; i < index - 1; i++) {
				n = n.next;
			}
			node.next = n.next;
			n.next = node;

		}

	}
	
	public void deleteAt(int index) {
		
		if(index == 0) {
			head=head.next;
		}
		else {
			Node n= head;
			Node n1=null;
			
			for(int i=0;i<index-1;i++) {
				n=n.next;
			}
			n1=n.next;
			n.next=n1.next;
			n1=null;
		}
	}

	public void show() {
		Node node = head;
		while (node.next != null) {
//			System.out.print(" "+node.data);
			System.out.println(node.data );
			node = node.next;
		}

	}

}
