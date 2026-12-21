package Stack_and_Queues.Practice;

import java.util.*;

public class Introduction {

	public static void main(String[] args) {
		
		Stack<Integer> st = new Stack<>();
		
		st.push(10);
		System.out.println(st);
		System.out.println(st.peek());
		
		st.push(20);
		System.out.println(st);
		System.out.println(st.peek());
		
		st.pop();
		System.out.println(st);
		System.out.println(st.peek());
		
		st.push(30);
		System.out.println(st);
		System.out.println(st.peek());
		
		st.push(40);
		System.out.println(st);
		System.out.println(st.peek());
		
		st.push(50);
		System.out.println(st);
		System.out.println(st.peek());
		
		st.pop();
		System.out.println(st);
		System.out.println(st.peek());
		System.out.println(st.size());
		
		st.pop();
		System.out.println(st);
		System.out.println(st.peek());
		System.out.println(st.size());
		
		st.pop();
		System.out.println(st);
		System.out.println(st.peek());
		System.out.println(st.size());
		
		st.pop();
		System.out.println(st);
		//System.out.println(st.peek());    //Exception : EmptyStackExcepton
		System.out.println(st.size());
		
		//st.pop(); 						 // Exception : EmptyStackExcepton
		System.out.println(st);
		System.out.println(st.size());
	}
}
