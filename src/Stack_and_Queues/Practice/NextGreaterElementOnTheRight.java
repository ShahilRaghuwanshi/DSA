//right to left
package Stack_and_Queues.Practice;
import java.util.*;

public class NextGreaterElementOnTheRight {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i =0 ; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
	
		int[] nge = new int[n];
		Stack<Integer> st = new Stack<>();
		st.push(arr[arr.length - 1]);
		nge[arr.length - 1] = -1;
		
		for(int i = arr.length - 2; i >= 0; i--) {
			while(st.size() > 0 && arr[i] >= st.peek()) {
				st.pop();
			}
			if(st.size() == 0) {
				nge[i] = -1;
			}else {
				nge[i] = st.peek();
			}
			st.push(arr[i]);
		}
		
		for(int i = 0; i < arr.length; i++) {
			System.out.print(nge[i] + " ");
		}
	}
}
