package CustomStack;

public class Main2 {

	
	public static void main(String[] args) {
		
//		Custom_Stack ss=new Dynamic_stack();    //size is not given here
		Custom_Stack ss=new Dynamic_stack(5);   // size is given
		
		ss.push(10);
		ss.push(20);
		ss.push(30);
		ss.push(40);
		ss.push(50);
		ss.push(60);    //here we extending the size of stack
		ss.push(70);
		ss.push(80);
		
		ss.show();
		System.out.println(ss.size());
		
	}
}
