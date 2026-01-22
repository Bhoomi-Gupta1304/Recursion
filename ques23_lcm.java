package recursion_assignment_1;

public class ques23_lcm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=4;
		int b=6;
		System.out.println(lcm(a,b));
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
	
	public static int lcm(int a,int b) {
		return (a*b) / gcd(a,b,a<b?a:b);
	}
	

}
