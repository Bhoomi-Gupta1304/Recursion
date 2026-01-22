package recursion_assignment_1;

public class ques9_palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1231;
		System.out.println(pal(re(n,0),n));
	}
	public static int re(int n,int i) {
		if(n==0) {
			return i;
		}
		
		return re(n/10,(n%10)+(i*10)) ;
	}
	public static boolean pal(int i,int n) {
		if(i==n) {
			return true;
		}
		return false;
	}
}
