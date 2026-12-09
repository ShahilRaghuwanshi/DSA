package TimeAndSpace;

import java.util.Scanner;

public class Sort_Dates {
	
	public static void sortDates(String[] arr) {
		//Write your code here
		countSort(arr,1000000, 100, 32);	//days(0 to 31)
		countSort(arr,10000, 100, 13);	//months(0 to 12)
		countSort(arr,1, 10000, 2501);	//years(given)
	}
	
	public static void countSort(String[] arr, int div, int mod, int range) {
		//Write your code here
		String[] ans = new String[arr.length];
		//make frequency arr
		int[] farr = new int[range];
		for(int i = 0; i < arr.length; i++) {
			farr[Integer.parseInt(arr[i], 10) / div % mod]++;
		}
		//convert it into prefix sum array 
		for(int i = 1; i < farr.length; i++) {
			farr[i] += farr[i - 1];
		}
		//stable sorting (filing ans array)
		for(int i = arr.length - 1; i >= 0; i--) {
			int pos = farr[Integer.parseInt(arr[i], 10) /div %mod] - 1;
			ans[pos] = arr[i];
			farr[Integer.parseInt(arr[i], 10) /div %mod]--;
		}
		//filling original array(filling arr array)
		for(int i = 0; i < arr.length; i++) {
			arr[i] = ans[i];
		}
	}
	
	public static void print(String[] arr) {
		for(int i = 0; i <arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		String[] arr = new String[n];
		for(int i = 0; i < arr.length; i++) {
			String str = sc.next();
			arr[i] = str;
		}
		sortDates(arr);
		print(arr);
	}
}
