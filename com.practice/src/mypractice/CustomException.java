package mypractice;

import java.util.Scanner;

public class CustomException {

	public static void main(String[] args) throws AkhilaException {
		//insted of closing sc.close() we will use this try with resources
		try(Scanner sc = new Scanner(System.in)){
		System.out.println("enter age");
		int age = sc.nextInt();
		if (age > 18) {
			System.out.println("you are eligible for vote");
		} else {
			throw new AkhilaException("babu neeku inka time vundi ra!!!");// this is checked exception compiler throwing
																			// error unhandle exception akhilaexception
																			// so we need to throws AkhilaException
			// it will throw only exception not discription because we dont have no arg
			// constructor, if we want discription we need to create parametarized
			// construtor in AkhilaException and pass the message
		}

	}

}
}