package recursion_assignment_1;

public class ques8_reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=123;
		System.out.println(re(n,0));
	}
	public static int re(int n,int i) {
		if(n==0) {
			return i;
		}
		
		return re(n/10,(n%10)+(i*10)) ;
	}

}
