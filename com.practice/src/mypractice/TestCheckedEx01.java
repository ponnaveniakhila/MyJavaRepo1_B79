package mypractice;

import java.io.File;
import java.io.IOException;

//For Every checked Exceptions, There ar two Scenatious
//IOException
//Scenatio1:When compiler checks--->createNewFile()
//Scenatio1:When you will get runtime Exceptio-->when dont find the folder or path the we will get 
public class TestCheckedEx01 {

	public static void main(String[] args) throws IOException {
		// we can create a file with File class
		// in File class there is no no-arg constructor so we can not create
		// the object
		// File f= new File();
		System.out.println("main method started");
		File f = new File("D:\\2. Akhila\\resume\\Old\\MIS\\hello123.txt");
		// createNewFile() it is not static method
		// f.createNewFile() it will give IOException. it is in IOpackage, it is parent
		// is EXception,EXception parent is Throwable,Throwable parent is object
//		try {
//			f.createNewFile();
//		} catch (IOException e) {
//			System.out.println(e.getMessage());
//
//		}
		f.createNewFile();
		System.out.println("main method ended");
	}

}
//instead of try catch block we will use the throws
//if you have a checked exception we will use throws.throws is a keyword it satisfy the compiler when we have checked exception.
//throws is main purpose is used to satisfy the compiler.
//diff b/w try catch and throws
//when ever you are looking for grace full terminaion then go for try catch blocks.
//if you are looking for just satisfy compiler then go for throws (this is abnormal termination)
//if we use try catch we will get grace full termination, but
//if we use throws we will get obnormal termination.
//if we want grace full we use try catch else throws

