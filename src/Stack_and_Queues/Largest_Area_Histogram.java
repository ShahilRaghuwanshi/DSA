package Stack_and_Queues;

import java.util.*;

public class Largest_Area_Histogram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if (n == 0) {
			System.out.println("largest area is : 0");
			return;
		}
		
		int[] arr = new int[n];
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		//right boundary - left boundary -1;
		//left boundary
		int[] lb = new int[n];
		Stack<Integer> st = new Stack<>();
		st.push(0);
		lb[0] = -1;
		
		for(int i = 0; i < arr.length; i++) {
			while(st.size() != 0 && arr[i] <= arr[st.peek()]) {
				st.pop();
			}
			if(st.size() == 0) {
				lb[i] = -1;
			}else {
				lb[i] = st.peek();
			}
			st.push(i);
		}
		
		//right boundary
		int[] rb = new int[n];
		st = new Stack<>();
		st.push(arr.length - 1);
		rb[arr.length - 1] = n;
		for(int i = arr.length - 2; i >= 0; i--) {
			while(st.size() != 0 && arr[i] <= arr[st.peek()]) {
				st.pop();
			}
			if(st.size() == 0) {
				rb[i] = n;
			}else {
				rb[i] = st.peek();
			}
			st.push(i);
		}
		
		//largest area
		int maxArea = 0;
		for(int i = 0; i < arr.length; i++) {
			int height = arr[i];
			int width = rb[i] - lb[i] - 1;
			int area = height * width;
			if(area > maxArea) {
				maxArea = area;
			}
		}
		System.out.println("largest area is : " + maxArea);
	}
}
