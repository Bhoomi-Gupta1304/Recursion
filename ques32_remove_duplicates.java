package recursion_assignment_1;

public class ques32_remove_duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="aabbsfkvkabbbbbbbbsfjrk";
		remove(s,"",0);
	}
	public static void remove(String s,String ans,int i) {
		if(i==s.length()) {
			System.out.println(ans);
			return;
		}
		char c=s.charAt(i);
		if(!(ans.contains(String.valueOf(c)))) {
			ans = ans + c; 
		}
		remove(s,ans,i+1);
	}

}
