package Stack_and_Queues;

import java.util.*;

public class Introduction_To_Stack {

	public static void main(String[] args) {
		Stack<Integer> st = new Stack<>();
		
		st.push(10);
		System.out.println(st + "-> " + st.peek()+ ", " + st.size());
		st.push(20);
		System.out.println(st + "-> " + st.peek() + ", " + st.size());
		st.push(30);
		System.out.println(st + "-> " + st.peek() + ", " + st.size());
		st.push(40);
		System.out.println(st + "-> " + st.peek() + ", " + st.size());
		st.pop();
		System.out.println(st + "-> " + st.peek() + ", " + st.size());
		st.pop();
		System.out.println(st + "-> " + st.peek() + ", " + st.size());
		st.pop();
		System.out.println(st + "-> " + st.peek() + ", " + st.size());
		
		/*
		st.pop();
		System.out.println(st + "-> " + st.peek() + ", " + st.size());
		This will give runtime error 
		because there is no more element left then how can be peek() work ?
		*/
		
		st.pop();
		System.out.println(st + "-> " + st.size());

	}
}
