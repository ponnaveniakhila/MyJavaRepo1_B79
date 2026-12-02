package mypractice;

import java.util.Scanner;

public class StringPalindrom {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		String name=sc.next();
		stringPalindrom(name);
		sc.close();

	}

	private static void stringPalindrom(String name) {
		int start=0;
		int end=name.length()-1;
		while(start<end) {
		if (name.charAt(start)!=name.charAt(end)){
			System.out.println("no");
			return;
		}
		
		start++;
		end--;
		
		
		}
		System.out.println("yes palindrame");
	}

}
