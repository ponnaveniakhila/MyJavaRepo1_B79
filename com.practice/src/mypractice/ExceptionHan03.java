package mypractice;

public class ExceptionHan03 {

	public static void main(String[] args) {
		String name = "srikanth";
		System.out.println(name.length());
		String str = "null";
		System.out.println(str.length());
		// null.any operation is nullpointexception

		try {
			System.out.println("string");
			String str1 = null;
			System.out.println(str1.length());
		} catch (Exception e) {
			e.printStackTrace();

		}
		System.out.println("hello");

	}

}
