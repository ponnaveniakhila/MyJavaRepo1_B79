package mypractice;

import java.util.Scanner;

public class ExceptionHand07 {
//Task 02/12
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int arr[]= {3,4,5,6,7};
		
	try {
		System.out.println("enter a value");
		String value=sc.next();
		int a= Integer.parseInt(value);
		System.out.println("enter another value");
		String value2=sc.next();
		int b= Integer.parseInt(value2);
		int output= a/b;
		System.out.println(output);
		try {
			System.out.println("enter arry index");
			int index=sc.nextInt();
			System.out.println(arr[index]);
		}catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
			
		}
		
			
	}catch(ArithmeticException e) {
		e.printStackTrace();
	}catch(NumberFormatException e) {
		e.printStackTrace();
		
	}
	finally {
		sc.close();
	}

	}

}
