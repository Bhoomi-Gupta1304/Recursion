package recursion_assignment_1;

public class ques22_GCD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=4;
		int b=6;
		System.out.println(gcd(a,b,a<b?a:b));
	}
	public static int gcd(int a,int b,int i) {
		if(a%i==0 && b%i==0) {
			return i;
		}
		if(i==0) {
			return i;
		}
		return gcd(a,b,i-1);
	}
	

}
