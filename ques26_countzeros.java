package recursion_assignment_1;

public class ques26_countzeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=20200003;
		System.out.println(z(n,0));
	}
	public static int z(int n,int c) {
		if(n==0) {
			return c;
		}
		if(n%10==0) {
			c++;
		}
		return z(n/10,c);
	}

}
