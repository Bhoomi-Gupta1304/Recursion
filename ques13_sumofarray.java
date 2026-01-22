package recursion_assignment_1;

public class ques13_sumofarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr= {1,2,3,1,0,5};
		System.out.println(s(arr,0));
	}
	public static int s(int[] arr,int i) {
		if(i==arr.length-1) {
			return arr[arr.length-1];
		}
		return s(arr,i+1) + arr[i];
	}

}
