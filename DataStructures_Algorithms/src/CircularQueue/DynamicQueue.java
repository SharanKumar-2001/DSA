package CircularQueue;

public class DynamicQueue extends circular_queue{

	public DynamicQueue() {
		super();
	}
	public DynamicQueue(int size) {
		super(size);
	}
	
	@Override
	public boolean insert(int item) {
		
		if(this.isFull()) {
			// double the array size
			int[] temp=new int [data.length*2];
			
			//copy the all previous items in new data
			
			for(int i=0;i<data.length;i++) {
				temp[i]=data[(front+i)%data.length];
			}
			front=0;
			end=data.length;
			data=temp;
		}
	
		return super.insert(item);
	}
	

}
