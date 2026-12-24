// right to left
package Stack_and_Queues.Practice;

import java.util.Scanner;
import java.util.Stack;

public class NextSmallerElementOnTheRight {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i =0 ; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
	
		int[] nse = new int[n];
		Stack<Integer> st = new Stack<>();
		st.push(arr[arr.length - 1]);
		nse[arr.length - 1] = -1;
		
		for(int i = arr.length - 2; i >= 0; i--) {
			while(st.size() > 0 && arr[i] <= st.peek()) {
				st.pop();
			}
			if(st.size() == 0) {
				nse[i] = -1;
			} else {
				nse[i] = st.peek();
			}
			st.push(arr[i]);
		}
		for (int i = 0; i < n; i++) {
            System.out.print(nse[i] + " ");
        }
	}
}
