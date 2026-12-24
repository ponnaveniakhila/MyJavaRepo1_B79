package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestLaptop {

	public static void main(String[] args) {
		Laptop l = new Laptop("akhila", 50000.0, "samsung", "i5 model");
		Laptop l1 = new Laptop("akhila", 50000.0, "samsung", "i5 model");

		Laptop l2 = new Laptop("Rahul", 60000.0, "Dell", "i7 model");

		Laptop l3 = new Laptop("Priya", 45000.0, "HP", "i3 model");

		Laptop l4 = new Laptop("Kiran", 70000.0, "Lenovo", "i7 model");

		Laptop l5 = new Laptop("Anil", 55000.0, "Acer", "i5 model");

		Laptop l6 = new Laptop("Sneha", 80000.0, "Apple", "M2 model");

		Laptop l7 = new Laptop("Ravi", 65000.0, "Dell", "i5 model");

		Laptop l8 = new Laptop("Pooja", 40000.0, "Samsung", "i3 model");

		Laptop l9 = new Laptop("Arun", 75000.0, "HP", "i7 model");

		Laptop l10 = new Laptop("Meena", 90000.0, "Asus", "Ryzen 7 model");
		List<Laptop> lis = new ArrayList<>();
		lis.add(l);
		lis.add(l1);
		lis.add(l2);
		lis.add(l3);
		lis.add(l4);
		lis.add(l5);
		lis.add(l6);
		lis.add(l7);
		lis.add(l8);
		lis.add(l9);
		lis.add(l10);
		Collections.sort(lis);
		for (Laptop lip : lis) {
			System.out.println(lip);

		}
//		List<Integer> list= new ArrayList<>();
//		list.add(10);
//		list.add(20);
//		list.add(30);
//		list.add(40);
//		Collections.sort(list);
//		//here Integer implemented the comparable interface and implement the compareTo() methods so
//		//it sored but when we are creating our own
//		//object like mobile, laptop it is not implemented the comparable interface so we want get out put for our user defined object we must need to 
//		//implemet the comparable interface.
//		System.out.println(list);

	}

}
