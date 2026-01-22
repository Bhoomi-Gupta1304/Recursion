package recursion_assignment_1;

public class n_to_one {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		natural(n);
	}
	public static void natural(int n) {
		
		if(n==1) {
			System.out.println(n);
			return;
		}
		System.out.println(n);
		natural(n-1);
		
	}

}
