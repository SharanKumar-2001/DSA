package CustomStack;

public class Dynamic_stack extends Custom_Stack {

	public Dynamic_stack() {
		super(); // it will call CustomStack()
	}

	public Dynamic_stack(int size) {
		super(size); // it will call customStack(int size)
	}

	@Override
	public boolean push(int item) {
		if (this.isFull()) {
			// double the size
			int[] temp = new int[data.length * 2];
//			System.arraycopy(data, 0, temp, 0, temp.length);
//			       OR
			
			//copy all previous items in new data
			for (int i = 0; i < data.length; i++) {
				temp[i] = data[i];

			}
			data = temp;

		}
		return super.push(item);
	}

}
