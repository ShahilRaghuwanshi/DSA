package Stack_and_Queues.Practice;
import java.util.*;

public class BalancedBracket {

	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		String str = sc.nextLine();
		
		Stack<Character> st = new Stack<>();
		for(int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			
			if(ch == '(' || ch == '{' || ch == '[') {
				st.push(ch);
			}
			else if(ch == ')' ) {
				if(st.size() == 0 || st.peek() != '(' ) {
					System.out.println(false);
					return;
				}
				st.pop();
			}
			else if(ch == '}') {
				if(st.size() == 0 || st.peek() != '{' ) {
					System.out.println(false);
					return;
				}
				st.pop();
			}
			else if(ch == ']') {
				if(st.size() == 0 || st.peek() != '[') {
					System.out.println(false);
					return;
				}
				st.pop();
			}
		}
		if(st.size() == 0) {
			System.out.println(true);
		}else {
			System.out.println(false);
		}
	}
}    
