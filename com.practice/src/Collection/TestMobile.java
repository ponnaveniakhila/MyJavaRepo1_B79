package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestMobile {

	public static void main(String[] args) {
		Mobile m= new Mobile("akhila", 50000.0, "samsung", "i5 model");
		Mobile m1 = new Mobile("akhila", 50000.0, "samsung", "i5 model");

		Mobile m2 = new Mobile("Rahul", 60000.0, "Apple", "iPhone 15");

		Mobile m3 = new Mobile("Priya", 45000.0, "OnePlus", "Nord 4");

		Mobile m4 = new Mobile("Kiran", 70000.0, "Samsung", "S24");

		Mobile m5 = new Mobile("Anil", 25000.0, "Redmi", "Note 13");

		Mobile m6 = new Mobile("Sneha", 80000.0, "Apple", "iPhone 16");

		Mobile m7 = new Mobile("Ravi", 35000.0, "Vivo", "V30");

		Mobile m8 = new Mobile("Pooja", 40000.0, "Oppo", "Reno 11");

		Mobile m9 = new Mobile("Arun", 55000.0, "Realme", "GT 6");

		Mobile m10 = new Mobile("Meena", 90000.0, "Google", "Pixel 9");
		List<Mobile> list= new ArrayList<>();
		list.add(m);
		list.add(m1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		list.add(m5);
		list.add(m6);
		list.add(m7);
		list.add(m8);
		list.add(m9);
		list.add(m10);
		//canot instantiate the type compartor
		//class 4 types
		// inside main method {} is called anonymous class.
		Comparator<Mobile> c= new Comparator<Mobile>(){

			

			@Override
			public int compare(Mobile o1, Mobile o2) {
				if (o1.getPrice()<o2.getPrice()) {
					return -1;
				}
				else if (o1.getPrice()<o2.getPrice()) {
					return 1;
				}
				else {
					return 0;
				}
			}
			
		};
		
		Collections.sort(list, c);
		for(Mobile l:list) {
			System.out.println(l);
		}

	}

}
