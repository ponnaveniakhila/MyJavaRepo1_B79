package mypractice;

import java.util.Scanner;

public class Pattrens1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter value");
		int a = sc.nextInt();
		sc.close();
		for (int i = 0; i < a; i++) {
			for (int j = 0; j < a; j++) {
				if (j % 2 == 0) {
					System.out.print("* ");
				} else {
					System.out.print("# ");
				}
			}
			System.out.println();
		}
		System.out.println("___________");
		for (int i = 0; i < a; i++) {
			for (int j = 0; j < a; j++) {
				if (i == 2 && j == 2) {
					System.out.print("# ");
				} else {
					System.out.print("* ");

				}

			}
			System.out.println();
		}
		System.out.println("___________");
		for (int i = 0; i < a; i++) {
			for (int j = 0; j < a; j++) {
				
				if (i == 2&& j>=1) {
					System.out.print(" ");
				} else {
					System.out.print("* ");

				}

			}
			System.out.println();
		}
	}
}
