package mypractice;

import java.util.Scanner;

public class Throw {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a number");
		int a= sc.nextInt();
		System.out.println("enter b number");
		int b= sc.nextInt();
		//enter a number
		//10
		//enter b number
		//0
		//Exception in thread "main" java.lang.ArithmeticException: / by zero
			//at com.practice/mypractice.Throw.main(Throw.java:13)
		//instead of JVM throw an exception
		if (b!=0) {
			System.out.println(a/b);
		}
		else {
			//throw new ArithmeticException();
			//enter a number
			//10
			//enter b number
			//0
			//Exception in thread "main" java.lang.ArithmeticException
			//	at com.practice/mypractice.Throw.main(Throw.java:24)

			// here it will not five the discription.here we are calling ArithmeticException class no arg ArithmeticException constructor
			//if we want the discrition we pass the string ArithmeticException parametarized constuctro 
			throw new ArithmeticException("don't send zero");
		//enter a number
			//10
			//enter b number
			//0
			//Exception in thread "main" java.lang.ArithmeticException: don't send zero
			//	at com.practice/mypractice.Throw.main(Throw.java:34)

		}

		

	}

}
