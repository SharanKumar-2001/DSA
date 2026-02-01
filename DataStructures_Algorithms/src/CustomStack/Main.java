package CustomStack;

import java.util.Arrays;

public class Main {

	public static void main(String[] args) throws Exception {
		/* here we are creating the array by using constructor,
		 *  implementation written in Custom_Stack class */
		Custom_Stack cs=new Custom_Stack(5);    //here we give the size or it takes default size
//		Custom_Stack cs=new Custom_Stack();    //it takes default size
		
		cs.push(10);
		cs.push(20);
		cs.push(30);
		cs.push(40);
		cs.push(50);
		
		
		
		cs.show();
		System.out.println(cs.size());
		
		
		

		

	}

}
