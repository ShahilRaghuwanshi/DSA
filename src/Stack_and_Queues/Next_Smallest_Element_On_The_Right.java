//right to left
package Stack_and_Queues;

import java.util.*;

public class Next_Smallest_Element_On_The_Right {

	public static void display(int[] a) {
		StringBuilder sb = new StringBuilder();
		
		for(int val : a) {
			sb.append(val).append('\n');
		}
		System.out.println(sb);
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int[] a = new int[n];
		for(int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		
		int[] nse = solve(a);
		display(nse);
		
	}
	
	public static int[] solve(int[] arr) {
		
		int[] nse = new int[arr.length];
		
		Stack<Integer> st = new Stack<>();
		st.push(arr[arr.length - 1]);
		nse[arr.length - 1] = -1;
		
		for(int i = arr.length - 2; i >= 0; i--) {
			
			while(st.size() > 0 && arr[i] <= st.peek()) {
				st.pop();
			}
			if(st.size() == 0)
			{
				nse[i] = -1;
			}
			else 
			{
				nse[i] = st.peek();	
			}
			st.push(arr[i]);
		}
		return nse;
	}
}
