package TimeAndSpace;

import java.util.Scanner;

public class PartitionAnArray {

	public static void partition(int[] arr, int pivot) {
		//Write Your Code Here
		// i to end ->		unknown elements
		// j to i - 1 ->	> pivot
		// 0 to j - 1 ->	<= pivot
		
		int i = 0;
		int j = 0;
		
		while(i < arr.length) {
			if(arr[i] > pivot) {
				i++;
			} else {
				swap(arr, i, j);
				i++;
				j++;
			}
		}
	}
	
	public static void swap(int[] arr, int i, int j) {
		System.out.println("Swapping " + arr[i] + " and " + arr[j]);
		int help = arr[i];
		arr[i] = arr[j];
		arr[j] = help;
	}
	
	public static void print(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Length: ");
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		System.out.println("Enter Array Elements: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Enter Pivot: ");
		int pivot = sc.nextInt();
		
		partition(arr, pivot);
		print(arr);
		
	}
}
