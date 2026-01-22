package recursion_assignment_1;

public class ques3_sum_of_natural {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		System.out.println(sum(n));
	}
	public static int sum(int n) {
		
		if(n==0) {
			return 0;
		}
		return sum(n-1)+n;
	}

}
