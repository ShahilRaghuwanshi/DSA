
package Java_OOPS.Build_Dynamic_Stack;

import java.util.Scanner;

public class Main {

    public static class CustomStack {

        int[] data;
        int tos;

        public CustomStack(int cap) {
        	//write your code here
            data = new int[cap];
            tos = -1;
        }

        int size() {
        	//write your code here
            return tos + 1;
        }

        void display() {
        	//write your code here
            for (int i = tos; i >= 0; i--) {
                System.out.print(data[i] + " ");
            }
            System.out.println();
        }

        void push(int val) {
        	//write your code here
            if (tos == data.length - 1) {
                int[] ndata = new int[2 * data.length];
                for(int i = 0; i < data.length; i++) {
                	ndata[i] = data[i];
                }
                data = ndata;
                
                tos++;
                data[tos] = val;
            } else {
                tos++;
                data[tos] = val;
            }
        }

        int pop() {
        	//write your code here
            if (tos == -1) {
                System.out.println("Stack Underflow");
                return -1;
            } else {
                int val = data[tos];
                tos--;
                return val;
            }
        }

        int top() {
        	//write your code here
            if (tos == -1) {
                System.out.println("Stack Underflow");
                return -1;
            } else {
                return data[tos];
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        CustomStack st = new CustomStack(n);

        while (sc.hasNext()) {

            String str = sc.next();

            if (str.equals("push")) {
                int val = sc.nextInt();
                st.push(val);
            }
            else if (str.equals("pop")) {
                System.out.println(st.pop());
            }
            else if (str.equals("top")) {
                System.out.println(st.top());
            }
            else if (str.equals("size")) {
                System.out.println(st.size());
            }
            else if (str.equals("display")) {
                st.display();
            }
        }

        sc.close();
    }
}
