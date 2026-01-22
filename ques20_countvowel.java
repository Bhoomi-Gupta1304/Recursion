package recursion_assignment_1;

public class ques20_countvowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="codingAAA";
		System.out.println(count(s,0,0));
	}
	public static int count(String s,int c,int i) {
		if(i==s.length()) {
			return c;
		}
		char ch = s.charAt(i);
		if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='i' || ch=='A' || ch=='E' ||ch=='I' || ch=='O' || ch=='U' ) {
			c++;
		}
		return count(s,c,i+1);
	}

}
