package recursion_assignment_1;

public class ques36_array_reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,3};
		reverse(arr,0);
	}
	public static void reverse(int[] arr,int i) {
		if(i==arr.length) {
			return;
		}
		reverse(arr,i+1);
		System.out.println(arr[i]);
	}

}
