package TimeAndSpace;

import java.util.Scanner;

public class SelectionSort {

	public static void selectionSort(int[] arr) {
		//Write your code here
		for(int i = 0; i <= arr.length - 2; i++) {
			int min = arr[i];
			int pos = i;
			
			for(int j = i + 1; j <= arr.length - 1; j ++) {
				if(isSmaller(arr, j, pos)) {
					min = arr[j];
					pos = j;
				}
			}
			swap(arr, i, pos);
		}
	}
	
	//Used for swapping ith and jth element of array
	public static void swap(int[] arr, int i, int j) {
		System.out.println("Swapping " + arr[i] + " and " + arr[j]);
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
	
	//return true if the element is smaller than jth element
	public static boolean isSmaller(int[] arr, int i, int j) {
		System.out.println("Comparing " + arr[i] + " and " + arr[j]);
		if(arr[i] < arr[j]) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static void print(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		selectionSort(arr);
		print(arr);
	}
}
