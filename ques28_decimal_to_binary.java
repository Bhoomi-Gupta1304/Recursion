package recursion_assignment_1;

public class ques28_decimal_to_binary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=133;
		System.out.println(d(n,0,0));
	}
	public static int d(int n,int c,int i) {
		if(n==0) {
			return c;
		}
		if(n%2==1) {
			c= (int)(Math.pow(10, i)) + c;
		}
		
		
		return d(n/2,c,i+1);
	}
	

}
