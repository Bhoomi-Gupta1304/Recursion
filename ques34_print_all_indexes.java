package recursion_assignment_1;

public class ques34_print_all_indexes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {1,2,2};
		int key=2;
		ind(arr,key,0);
	}
	public static void ind(int[] arr,int key,int i) {
		if(i==arr.length) {
			return;
		}
		if(arr[i]==key) {
			System.out.println(i);
		}
		ind(arr,key,i+1);
	}

}
