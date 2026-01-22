package recursion_assignment_1;

public class ques38_largest_digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=302;
		s(n,0);
	}
	public static void s(int n,int c) {
		if(n==0) {
			System.out.println(c);
			return;
		}
		s(n/10,(n%10>c)?(n%10):c);
	}

}
