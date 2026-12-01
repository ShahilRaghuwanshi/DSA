package TimeAndSpace;

import java.util.Scanner;

public class QuickSort {

	public static void quickSort(int[] arr, int lo, int hi) {
		//Write your code here
		if(lo >= hi) {
			return;
		}
		
		int pivot = arr[hi];
		int pi = partition(arr, pivot, lo, hi);
		quickSort(arr, lo, pi - 1);
		quickSort(arr, pi + 1, hi);
	}
	
	public static int partition(int[] arr, int pivot, int lo, int hi) {
		System.out.println("Pivot -> " + pivot);
		int i = lo, j = lo;
		while(i <= hi) {
			if(arr[i] <= pivot) {
				swap(arr, i, j);
				i++;
				j++;
			}else {
				i++;
			}
		}
		System.out.println("pivot index ->  " + (j - 1));
		return j - 1;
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
		
		quickSort(arr, 0, arr.length - 1);
		print(arr);
		
	}
}
