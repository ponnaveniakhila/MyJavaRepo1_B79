package mypractice;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandle {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// InputMismatchException if i enter more than int

		// we canot use only try , must use catch

		try {
			System.out.println("enter a number");
			int a = sc.nextInt();
			System.out.println("enter b number");
			int b = sc.nextInt();
			System.out.println(a / b);
			// if you have multiple exception in your code you can write multiple catches

//		} catch (ArithmeticException e) {
//			// here we are not creteing the obj for arthemeticexception class jvm will
//			// create it
//			System.err.println("Error");
//			e.printStackTrace();
//			System.err.println("Error1");
//
//		} catch (InputMismatchException e) {
//			e.printStackTrace();
//
//		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		sc.close();
		// this is grace full termication.
		System.out.println("hello");
		System.out.println("how are you!!!");

	}

}
