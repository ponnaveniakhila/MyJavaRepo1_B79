package mypractice;

import java.util.Scanner;

public class Pattrens {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter value");
		int a = sc.nextInt();
		sc.close();

		// stars
		for (int i = 0; i < a; i++) {
			for (int j = 0; j <= a - i; j++) {
				System.out.print("*");

			}
			System.out.println();
		}
		System.out.println("***********");

		for (int i = 0; i < a; i++) {
			for (int j = 0; j < a; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		System.out.println("***********");
		for (int i = 0; i < a; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print("*");

			}
			System.out.println();
		}
		
		System.out.println("***********");
		for (int i=0;i<a;i++) {
			for (int j=0;j<a;j++) {
				if (i%2==0) {
					System.out.print("# ");
				}
				else {
					System.out.print("* ");
				}
			}
			System.out.println();
		}
		
	}

}
