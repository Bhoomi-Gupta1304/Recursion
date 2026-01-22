package recursion_assignment_1;

public class ques41_sum_alternate_digit {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=30246;
		int x= (length(n,0));
		if(x%2==0) {
			s(n,0);
		}
		else {
			 g(n,0) ;
		}
	}
	public static void s(int n,int c) {
		if(n==0) {
			System.out.println(c);
			return;
		}
		s(n/100,c+(n/10)%10);
		
	}
	public static void g(int n,int c) {
		if(n==0) {
			System.out.println(c);
			return;
		}
		g(n/100,c+ (n%10));
	}
	public static int length(int n,int c) {
		if(n==0) {
			return c;
		}
		return length(n/10,c+1);
	}
	// orrrrrrrrrrrrrrrrrr
	// take sum of digits and then  subtract the sum of  alternate digits starting from end............
}
