package array.com;

public class Even_digits_inArray {
	public static void main(String[] args) {
		int[] nums= {12,345,2,6,7896};
		System.out.println(findnumbers(nums));
	}
	
	static int findnumbers(int[] nums) {
		int count=0;
		for(int num:nums) {
			if(even(num)) {
				count++;
			}
		}
		return count;
		
	}
	
	
	static boolean even(int num) {
		int numofdigits=digits2(num);
		
//		if(numofdigits%2==0) {
//			return true;
//		}
//		return false;
		//or
		return numofdigits%2==0;
		
	}
	static int digits(int num) {
		int count=0;
		
		if(num==0) {
			return -1;
		}
		if(num<0) {
			return num * -1;  //negitive value convert into positive
		}
		
		while(num>0) {
			count++;
			num=num/10;
		}
		return count;
	}
	
	//short cut to find the digits
	static int digits2(int num) {
		return (int)(Math.log10(num))+1;
	}
	

}


