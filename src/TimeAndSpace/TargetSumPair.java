package TimeAndSpace;

import java.util.Arrays;
import java.util.Scanner;

public class TargetSumPair {
	
	public static void targetSumPair(int[] arr, int target) {
		//write your code here
		Arrays.sort(arr);
		
		int left = 0;
		int right = arr.length - 1;
		
		while(left < right) {
			if(arr[left] + arr[right] > target) {
				right--;
			}else if(arr[left] + arr[right] < target) {
				left++;
			}else {
				System.out.println(arr[left] + ", " + arr[right]);
				left++;
				right--;
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr =  new int[n];
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int target = sc.nextInt();
		targetSumPair(arr, target);
	}
}
