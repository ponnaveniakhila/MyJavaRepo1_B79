package mypractice;

import java.util.Arrays;

public class ReverseArray {
static int arr[]= {1,2,3,4,5};
	public static void main(String[] args) {
		
		reverseArray(arr);
System.out.println(Arrays.toString(arr));
	}
	private static void reverseArray(int[] arr) {
		
		int start=0;
		int end=arr.length-1;
		int temp=0;
		while (start<end) {
			
				
				temp=arr[end];
				arr[end]=arr[start];
				arr[start]=temp;
			
			start++;
			end--;
			
		}
	}

}
