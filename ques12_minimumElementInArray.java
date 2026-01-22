package recursion_assignment_1;

public class ques12_minimumElementInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int [] arr= {1,2,3,1,0,5};
		 System.out.println(mi(arr,0));
	}
	public static int mi(int [] arr,int i) {
		if(i==arr.length-1) {
			return Integer.MAX_VALUE;
		}
		return (mi(arr,i+1) < arr[i])? mi(arr,i+1) : arr[i];
	}

}
