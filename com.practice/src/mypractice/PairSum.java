package mypractice;

public class PairSum {
static int arr[]= {1,2,3,4,5};
	public static void main(String[] args) {
		int sum=10;
		pairSum(arr,sum);

	}
	private static void pairSum(int[] arr, int sum) {
		int start =0;
		int end=arr.length-1;
		while(start<end) {
			
			if (sum==arr[start]+arr[end]) {
				System.out.println(arr[start]+"-->"+arr[end]);
return;				
			}
			else if(sum>arr[start]+arr[end]) {
				start++;
				
			}
			else {
				end--;
			}
			
		}
		System.out.println("not found");
	}

}
