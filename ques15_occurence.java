package recursion_assignment_1;

public class ques15_occurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,2,3,2};
		int item=3;
		System.out.println(s(arr,0,0,item));
	}
	public static int s(int[] arr,int i,int c,int item) {
		if(i==arr.length) {
			return c;
		}
		if(arr[i]==item) {
			c++;
		}
		return(s(arr,i+1,c,item));
	}

}
