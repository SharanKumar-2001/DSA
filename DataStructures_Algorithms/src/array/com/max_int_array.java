package array.com;

public class max_int_array {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("Maximum number in the given index is: "+maxrange(arr, 1, 4));

	}
	
	// work on edge cases here, like array being null
    private static int maxrange(int[] arr,int start,int end) {
    	
    	 if(arr==null) {
    		 return -1;
    	 }
    	 if(end > start) {
    		 return -1;
    	 }
    	 int max=arr[start];
    	 for(int i=start;i<=end;i++) {
    		 if(arr[i]>max) {
        		 max=arr[i];
        	 }
    	 }
		return max;
     }
	private static int max(int[] arr) {
		int max=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		return max;
	
		
	}

}
