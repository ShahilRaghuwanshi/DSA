//	left to right
package Stack_and_Queues.Practice;

import java.util.Scanner;
import java.util.Stack;

public class Next_Smallest_Element_on_the_right_2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i =0 ; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
	
		int[] nse = new int[n];
		Stack<Integer> st = new Stack<>();
		st.push(0);
		
		for(int i = 1; i < arr.length; i++) {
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
		
		for (int i = 0; i < n; i++) {
            System.out.print(nse[i] + " ");
        }
	}
}
