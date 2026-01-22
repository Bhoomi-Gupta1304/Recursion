package recursion_assignment_1;

public class ques6_countdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1234566666;
		System.out.println(count(n,0));
	}
	public static int count(int n,int i) {
		if(n==0) {
			return i;
		}
		return count(n/10,i+=1);
	}

}
