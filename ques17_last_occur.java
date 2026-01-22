package recursion_assignment_1;

public class ques17_last_occur {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,4,2,4,2};
		int item=2;
		System.out.println(index(arr,item,arr.length-1));
	}
	public static int index(int [] arr,int item,int i) {
		if(i==0) {
			return -1;
		}
		if(arr[i]== item) {
			return i;
		}
		return index(arr,item,i-1);
	}
}
