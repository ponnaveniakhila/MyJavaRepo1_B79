package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class ArrayListT02 {

	public static void main(String[] args) {
		ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(10, 7, 2, 3, 5));
		ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(6, 1, 9, 2));
		ArrayList<Integer> list3 = new ArrayList<>();
		list3.addAll(list1);
		list3.addAll(list2);
		System.out.println(list3);
		System.out.println("sort the list");
		Collections.sort(list3);
		System.out.println(list3);

		System.out.println("reverse the list");
		Collections.reverse(list3);
		System.out.println(list3);

		System.out.println("min number the list");
		System.out.println(Collections.min(list3));

		System.out.println("max number the list");

		System.out.println(Collections.max(list3));

		System.out.println(" shuffle the list");

		Collections.shuffle(list3);
		System.out.println(list3);
		System.out.println(" count frequency the list");
		System.out.println(Collections.frequency(list3, 2));
		Collections.sort(list3);
		System.out.println(" find the index  the  sorted list");
		System.out.println(Collections.binarySearch(list3, 7));
		System.out.println(" swap the  element   in the  list");
		Collections.swap(list3, 0, 2);
		System.out.println(list3);
		System.out.println(" replace  the  element with another element in the  list");
		Collections.replaceAll(list3, 2, 100);
		System.out.println(list3);
		System.out.println(" fill  the  elements with specific element in the  list");
		Collections.fill(list3, 50);
		System.out.println(list3);

		System.out.println(" Rotates elements by a specified distance.");
		ArrayList<Integer> a = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

		Collections.rotate(a, 2);

		System.out.println(a);
		System.out.println(" Checks whether two lists have any common elements.");

		System.out.println(Collections.disjoint(Arrays.asList(10, 20), Arrays.asList(30, 40)));

		System.out.println("copying one list in another");
		ArrayList<Integer> src = new ArrayList<>(Arrays.asList(10, 20, 30));

		ArrayList<Integer> dest = new ArrayList<>(Arrays.asList(0, 0, 0));

		Collections.copy(dest, src);

		System.out.println("Source: " + src);
		System.out.println("Destination: " + dest);
	}

}
