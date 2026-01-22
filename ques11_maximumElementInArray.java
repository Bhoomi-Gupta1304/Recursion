package recursion_assignment_1;

public class ques11_maximumElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr= {8,2,3,4,2,1,7,9};
		System.out.println(ma(arr,0));
	}
	public static int ma(int [] arr,int i) {
		if(i==arr.length) {
			return Integer.MIN_VALUE;
		}
		return (ma(arr,i+1)> arr[i]) ? ma(arr,i+1) : arr[i];
	}

}
