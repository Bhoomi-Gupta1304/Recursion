package recursion_assignment_1;

public class ques19_countevenNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,4};
		System.out.println(ev(arr,0,0));
		}
	public static int ev(int[] arr,int i,int c) {
		if(i==arr.length) {
			return c;
		}
		if(arr[i]%2==0) {
			c++;
		}
		
		return ev(arr,i+1,c);
	}
	

}
