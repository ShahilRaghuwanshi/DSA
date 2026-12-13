package Stack_and_Queues;

import java.util.*;

public class Balanced_Brackets {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		Stack<Character> st = new Stack<>();
		for(int i = 0; i < str.length(); i++) {
			Character ch = str.charAt(i);
			
			if(ch == '(' || ch == '{' || ch == '[') {
				st.push(ch);
				
			} else if(ch == ')') {
				if(st.size() == 0) {
					System.out.println(false);
					return;
				} else if(st.peek() != '(') {
					System.out.println(false);
					return;
				} else {
					st.pop();
				}
				
			} else if(ch == '}') {
				if(st.size() == 0) {
					System.out.println(false);
					return;
				} else if(st.peek() != '{') {
					System.out.println(false);
					return;
				} else {
					st.pop();
				}
				
			} else if(ch == ']') {
				if(st.size() == 0) {
					System.out.println(false);
					return;
				} else if(st.peek() != '[') {
					System.out.println(false);
					return;
				} else {
					st.pop();
				}
			}
		}
		if(st.size() == 0) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
	}
}
