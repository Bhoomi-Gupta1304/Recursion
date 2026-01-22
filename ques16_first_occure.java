package recursion_assignment_1;

public class ques16_first_occure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {3,4,2,4,2};
		int item=2;
		System.out.println(index(arr,item,0));
	}
	public static int index(int [] arr,int item,int i) {
		if(i==arr.length) {
			return -1;
		}
		if(arr[i]== item) {
			return i;
		}
		return index(arr,item,i+1);
		//for last occurence pass i-1 instead of i+1;
		
	}

}
