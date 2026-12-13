package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListMethods {

	public static void main(String[] args) {

		// List<String> L= new LinkedList<>();
		// List<String> L= new Stack<>();
		// List<String> L= new Vector<>();
		// List<String> L= new CopyOnWriteArrayList <>();
		// the above all are give the same out as arraylist [akhila, Maruthi, anji,
		// laxmi, shanu, gowthami]
		List<String> L = new ArrayList<>();
		L.add("akhila");
		L.add("Maruthi");
		L.add("anji");
		L.add("laxmi");
		L.add("shanu");
		L.add("gowthami");
		// insertion order preserved
		System.out.println(L);
		L.add("Sunny");
		System.out.println(L);
		L.add(2, "anusha");
		System.out.println(L);
		List<Integer> l1 = new ArrayList<>();
		// here intially the size is zero but you are adding 2 index so indexOutOfBound
		// extepi=tion
		// l1.add(2,5);
		// addAll()
		List<Integer> list1 = new ArrayList<>(Arrays.asList(10, 20, 30));

		List<Integer> list2 = new ArrayList<>(Arrays.asList(40, 50, 60));

		list1.addAll(list2);

		System.out.println(list1);
		// addAll(int index, Collection c)
		List<Integer> list3 = new ArrayList<>(Arrays.asList(10, 20, 30));

		List<Integer> list4 = new ArrayList<>(Arrays.asList(40, 50));

		list3.addAll(1, list4);

		System.out.println(list3);
		System.out.println("************ Removing methods");
		List<Integer> number = new ArrayList<>(Arrays.asList(40, 50, 70, 80, 90, 40));
		List<Integer> number1 = new ArrayList<>();
		number1.add(40);
		number1.add(100);
		number1.add(140);
		number1.add(1, 240);
		number1.add(2, 440);
		number1.add(80);
		System.out.println(number1);
		number1.set(0, 500);
		System.out.println(number1);

		for (int i = 0; i < number1.size(); i++) {
			System.out.println(number1.get(i));
		}
		System.out.println("************ Removing methods");

		System.out.println(number.remove(2));
		System.out.println(number);
		// it will covert the Integer to Object data type
		System.out.println(number.remove(Integer.valueOf(40)));
		System.out.println(number);
		// removeAll()
		List<Integer> list7 = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
		List<Integer> list8 = new ArrayList<>(Arrays.asList(20, 40));
		list7.retainAll(list8);
		System.out.println(list7);
		System.out.println(list8);
		list7.removeAll(list8);
		System.out.println(list7);

		List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30));

		list.clear();

		System.out.println(list);
		System.out.println(list.size());
		System.out.println(list.isEmpty());
		List<String> list9 = new ArrayList<>(Arrays.asList("Java", "SQL", "HTML"));

		System.out.println(list9.contains("Java"));
		System.out.println(list9.contains("Python"));

		List<Integer> list10 = new ArrayList<>(Arrays.asList(10, 20, 30, 40));

		List<Integer> list11 = new ArrayList<>(Arrays.asList(20, 30));

		System.out.println(list10.containsAll(list11));

		// indexof
		List<Integer> list12 = new ArrayList<>(Arrays.asList(10, 30, 20, 40));

		System.out.println(list12.indexOf(20));
		System.out.println(list12.lastIndexOf(50));
		System.out.println(list12.lastIndexOf(20));
		System.out.println("iterator()");
		List<Integer> list13 = new ArrayList<>(Arrays.asList(10, 20, 30, 40));

		Iterator<Integer> itr = list13.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("iterator() removing elemetns");
		List<Integer> list14 = new ArrayList<>(Arrays.asList(10, 15, 20, 25, 30));

		Iterator<Integer> itr1 = list14.iterator();

		while (itr1.hasNext()) {
			int n = itr1.next();

			if (n % 2 == 0) {
				itr1.remove();
			}
		}

		System.out.println(list14);
		System.out.println("ListIterator()");
		List<String> list15 = new ArrayList<>(Arrays.asList("Java", "SQL", "HTML"));

		ListIterator<String> itr2 = list15.listIterator();

		while (itr2.hasNext()) {
			System.out.println(itr2.next());
		}

		while (itr2.hasPrevious()) {
			System.out.println(itr2.previous());
		}
		System.out.println("staring form index");
		List<Integer> list16 = new ArrayList<>(Arrays.asList(10, 20, 30, 40));

		ListIterator<Integer> itr3 = list16.listIterator(2);

		while (itr3.hasNext()) {
			System.out.println(itr3.next());
		}
System.out.println("getting element");
List<String> list17 =
new ArrayList<>(Arrays.asList(
    "Java", "Python", "SQL", "HTML"
));

System.out.println(list17.get(0));
System.out.println(list17.get(2));
System.out.println("portion of list sublist");
List<Integer> list18 =
new ArrayList<>(
    Arrays.asList(10, 20, 30, 40, 50)
);

List<Integer> result = list18.subList(1, 4);

System.out.println(result);
System.out.println("modifying sub list");
List<Integer> list19 =
new ArrayList<>(Arrays.asList(10, 20, 30, 40));

List<Integer> sub = list19.subList(1, 3);

sub.set(0, 200);

System.out.println(list19);
System.out.println(sub);
System.out.println("Ascending order:");
List<Integer> list20 =
new ArrayList<>(Arrays.asList(40, 10, 30, 20));

list20.sort(Comparator.naturalOrder());

System.out.println(list20);
System.out.println("Descending order:");

List<Integer> list21=
new ArrayList<>(Arrays.asList(40, 10, 30, 20));

list21.sort(Comparator.reverseOrder());

System.out.println(list21);
System.out.println("Replaces every element using a given operation.");
	
List<Integer> list22 =
new ArrayList<>(Arrays.asList(10, 20, 30));

list22.replaceAll(n -> n * 2);

System.out.println(list22);
System.out.println("Convert all names to uppercase:");
List<String> names =
new ArrayList<>(Arrays.asList("java", "sql", "html"));

names.replaceAll(s -> s.toLowerCase());

System.out.println(names);
List<String> names1 =
new ArrayList<>(Arrays.asList("java", "sql", "html"));

names1.replaceAll(s -> s.toUpperCase());

System.out.println(names1);
	
	
	
	
	
	
	
	
	
	}

}
