package lab7;
/**
 * Write a method that uses a divide-and-conquer strategy to 
 * find the maximum value in an integer array. The maximum value 
 * of a one-element array is that element. The maximum of any other 
 * array is the maximum of the left half, or the maximum of the right
 *  half, whichever is larger. This is similar to ArraySum.
 *  
 * @author saratheriault
 *
 */

public class MaxValueFinder {
	
	public static void main(String[] args) {
	 int[] arr = {1, 2, 3, 4, 5};
	 int[] arr2 = {4, 6, 7, 8, 2};
	 int max = findMaxValue(arr, 0, arr.length - 1);
	 System.out.println(max);
	 System.out.println(findMaxValue(arr2, 0, arr2.length - 1));
		
	}
	
	public static int findMaxValue(int[] arr, int start, int end) {
		if(start == end) {
			return arr[start];
		}
		else {
				int mid = (start + end) / 2;
				int leftMax = findMaxValue(arr, start, mid);
				int rightMax = findMaxValue(arr, mid + 1, end);
		      return Math.max(leftMax, rightMax);
		}
		
	}

}
