package recursion_assignment_1;

public class ques35_strictly_increasing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,2,3};
		System.out.println(s(arr,0));
	}
	public static boolean s(int[] arr,int i) {
		if (i == arr.length - 1 || arr.length == 0) {
            return true;
        }
		if(arr[i]>=arr[i+1]) {
			return false;
		}
		return s(arr,i+1);
	}

}
