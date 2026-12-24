//right to left: 

package Stack_and_Queues.Practice;

import java.util.*;

public class Next_Smaller_Element_On_The_Left {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if (n == 0) {
			return;
		}
		
		int[] arr = new int[n];
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		int[] nse = new int[n];
		Stack<Integer> st = new Stack<>();
		st.push(arr.length - 1);
		
		for(int i = arr.length - 2; i >= 0; i--) {
			while(st.size() != 0 && arr[i] <= arr[st.peek()]) {
				int pos = st.peek();
				nse[pos] = arr[i];
				st.pop();
			}
			st.push(i);
		}
		while(st.size() != 0) {
			int pos = st.peek();
			nse[pos] = -1;
			st.pop();
		}
		
		for(int i = 0; i < arr.length; i++) {
			System.out.print(nse[i]+ " ");
		}
	}
}
