package recursion_assignment_1;

public class ques40_remove_x {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="xoxaddxdjicxjxxjixjciso";
		f(s,"");
	}
	public static void f(String s,String ans) {
		if(s.length()==0) {
			System.out.println(ans);
			return;
		}
		if(s.charAt(0)!='x' || s.charAt(0)!='X') {
			ans = s.charAt(0) +ans;
		}
		f(s.substring(1),ans);
	}
	

}
