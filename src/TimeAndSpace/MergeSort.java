package TimeAndSpace;

import java.util.Scanner;

public class MergeSort {

	public static int[] mergeSort(int[] arr, int lo, int hi) {
		//Write your code here
		if(lo == hi) {
			int[] ba = new int[1];
			ba[0] = arr[lo];
			return ba;
		}
		
		int mid = (lo + hi) / 2;
		int[] fsh = mergeSort(arr, lo, hi);
		int[] ssh = mergeSort(arr, mid + 1, hi);
		int[] fsa = mergeTwoSortedArrays(fsh, ssh);
		return fsa;
	}
	
	//used for merging two sorted arrays
	public static int[] mergeTwoSortedArrays(int[] a, int[] b) {
		System.out.println("Merging these two arrays ");
		System.out.println("left array -> ");
		print(a);
		System.out.println("right array -> ");
		print(b);
		int i = 0, j = 0, k = 0;
		int[] ans = new int[a.length + b.length];
		while(i < a.length && j < b.length) {
			if(a[i] <= b[j]) {
				ans[k] = a[i];
				i++;
				k++;
			}else {
				ans[k] = b[j];
				j++;
				k++;
			}
		}
		
		while(i < a.length) {
			ans[k] = a[i];
			i++;
			k++;
		}
		
		while(j < b.length) {
			ans[k] = b[j];
			j++;
			k++;
		}
		return ans;

	}
	
	public static void print(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		for(int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
		
		int m = sc.nextInt();
		int[] b = new int[n];
		for(int i = 0; i < b.length; i++) {
			b[i] = sc.nextInt();
		}
		
		int[] mergedArray = mergeTwoSortedArrays(a, b);
		print(mergedArray);
	}
}
