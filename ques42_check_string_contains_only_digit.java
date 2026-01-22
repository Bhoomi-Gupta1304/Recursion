package recursion_assignment_1;

public class ques42_check_string_contains_only_digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="1234";
		x(s);
	}
	public static void x(String s) {
		if(s.length()==0) {
			System.out.println("True");
			return;
		}
		if(s.charAt(0)< '0' || s.charAt(0)> '9') {
			System.out.println("False");
			return;
		}
		x(s.substring(1));
	}

}
