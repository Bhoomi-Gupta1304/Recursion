package recursion_assignment_1;

public class ques29_string_palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="madam";
		System.out.println(pal(s,0,s.length()-1));
	}
	public static boolean pal(String s,int i,int j) {
		if(i>=j) {
			return true;
		}
		if(s.charAt(i) != s.charAt(j)) {
			return false;
		}
		return pal(s,i+1,j-1);
	}

}
