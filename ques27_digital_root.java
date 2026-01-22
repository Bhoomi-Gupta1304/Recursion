package recursion_assignment_1;

public class ques27_digital_root {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=9876;
		System.out.println(d(n));
	}
	public static int d(int n) {
		if(n/10==0) {
			return n;
		}
		return d(c(n,0));
	}
	public static int c(int n,int s) {
		if(n==0) {
			return s;
		}
		return c(n/10,s+ (n%10));
	}

}
