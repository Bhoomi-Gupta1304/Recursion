package recursion_assignment_1;

public class ques4_factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		System.out.println(fac(n));
	}
	public static int fac(int n) {
		if(n==1) {
			return 1;
		}
		return fac(n-1)*n;
	}

}
