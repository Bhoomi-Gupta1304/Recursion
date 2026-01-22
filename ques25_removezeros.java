package recursion_assignment_1;

public class ques25_removezeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=102000203;
		System.out.println(s(n,0,0));
	}
	public static int s(int n,int c,int i) {
		if(n==0) {
			return c;
		}
		if(n%10!=0) {
			c= (n%10)*(int)(Math.pow(10,i)) + c;
			i++;
		}
		return s(n/10,c,i);
	}

}
