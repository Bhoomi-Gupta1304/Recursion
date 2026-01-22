package recursion_assignment_1;

public class ques33_count_words {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="I am Bhoomi Gupta";
		System.out.println(w(s.trim(),0));
	}
	public static int w(String s,int c) {
		if(s.length()==0) {
			return c+1;
		}
		if(String.valueOf(s.charAt(0)).equals(" ")) {
			c++;
		}
		return w(s.substring(1),c);
	}

}
