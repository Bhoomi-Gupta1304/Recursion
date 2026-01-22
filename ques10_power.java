package recursion_assignment_1;

public class ques10_power {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=2;
		int b=4;
		System.out.println(pow(a,b));
	}
	public static int pow(int a,int b) {
		if(b==0) {
			return 1;
		}
		return pow(a,b-1) * a;
	}

}
