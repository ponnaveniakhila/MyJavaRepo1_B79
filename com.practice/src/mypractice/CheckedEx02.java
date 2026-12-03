package mypractice;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

//FileNotFoundException.
//senario1: when we create a object for filereader.
//senario2; when file not avalable.
public class CheckedEx02 {

	public static void main(String[] args) throws FileNotFoundException, IOException, InterruptedException {
		System.out.println("main method started");
		// in FileReader except 3 types of paramter.
		// unhandled exception type FileNotFoundException so we wrote throws
		// FileNotFoundException
		FileReader fr = new FileReader("D:\\2. Akhila\\resume\\Old\\MIS\\hello123.txt");
//Unhandled exception type IOException
		int i = fr.read(); // this method return int value so we stroed in i

		// System.out.println((char)i); //here we converting int value to char.
//at the end it will give -1 int value so i!=-1
		while (i != -1) {
			System.out.print((char) i);
			i = fr.read();
			Thread.sleep(1000);// it will give the out after a sceond. must throw the  InterruptedException
		}
		System.out.println("main method started");
	}

}
