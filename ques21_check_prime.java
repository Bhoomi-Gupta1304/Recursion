package recursion_assignment_1;

public class ques21_check_prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=132;
		System.out.println(prime(n,2));
	}
	public static boolean prime(int n,int i) {
		if(i==n/2+1) {
			return true;
		}
		if(n%i==0) {
			return false;
		}
		
		return prime(n,i+1);
	}

}
