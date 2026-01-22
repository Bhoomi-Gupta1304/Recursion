package recursion_assignment_1;

public class ques24_sum_of_even_digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=123455;
		System.out.println(sum(n,0));
	}
	public static int sum(int n,int s) {
		if(n==0) {
			return s;
		}
		return sum(n/100,s+(n%10));
	}

}
