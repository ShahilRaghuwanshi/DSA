package Stack_and_Queues;

import java.util.*;

public class Duplicate_Brackets {

	public static void main(String[] args) {		
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		
		Stack<Character> st = new Stack<>();

		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if(ch == ')') {
				if(st.peek() == '(') {
					System.out.println("True");
					return;
				}else {
					while(st.peek() != '(') {
						st.pop();
					}
					st.pop();
				}	
			} else {
				st.push(ch);
				
			}
		}
	}
}
