package TimeAndSpace;

public class QuickSort {

	public static void quickSort(int[] arr, int lo, int hi) {
		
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
}
