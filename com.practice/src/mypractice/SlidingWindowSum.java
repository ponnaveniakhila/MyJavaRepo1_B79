package mypractice;

import java.util.Scanner;

public class SlidingWindowSum {

	public static void main(String[] args) {
		int arr []= {10,20,30,40,50};
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the days");
		int days= sc.nextInt();
		int windowsum=0;
		for (int i=0; i<days;i++) {
			windowsum=windowsum+arr[i];
			
			
		}
		
		System.out.println("sum "+windowsum);
		System.out.println("avg "+windowsum/days);
		
		for (int j=1;j<=arr.length-days ;j++) {
			windowsum=windowsum- arr[j-1];
			windowsum=windowsum + arr[j+days-1];
			System.out.println("sum "+windowsum);
			System.out.println("avg "+windowsum/days);
	}
	

}
}
