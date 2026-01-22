package recursion_assignment_1;

public class ques30_length_of_string {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="hello";
		System.out.println(l(s,0));
	}
	public static int l(String s,int c) {
		if(s.equals("")) {
			return c;
		}
		return l(s.substring(1),c+1);
	}
}
