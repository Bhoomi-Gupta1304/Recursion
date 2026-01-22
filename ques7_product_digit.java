package recursion_assignment_1;

public class ques7_product_digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=12345;
		System.out.println(pro(n));
	}
	public static int pro(int n) {
		if(n==0) {
			return 1;
		}
		int i=n%10;
		return (pro(n/10) * i);
	}

}
