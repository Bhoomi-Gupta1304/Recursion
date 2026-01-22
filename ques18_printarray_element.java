package recursion_assignment_1;

public class ques18_printarray_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr= {1,2,3};
		s(arr,0);
	}
	public static void s(int[] arr,int i) {
		if(i==arr.length) {
			return;
		}
		System.out.println(arr[i]);
		s(arr,i+1);
	}

}
