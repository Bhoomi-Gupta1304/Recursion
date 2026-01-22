package recursion_assignment_1;

public class ques39_count_consonant {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="codeeffffffe";
		con(s,0,0);
	}
	public static void con(String s,int i,int c) {
		if(s.length()==0) {
			System.out.println(c);
			return;
		}
		char j=s.charAt(0);
		if(j != 'a' && j!='e' && j != 'i' && j!='o' && j != 'u' && j!='A' && j != 'E' && j!='I' && j != 'O' && j!='U' ) {
			c++;
		}
		con(s.substring(1),i+1,c);
	}

}
