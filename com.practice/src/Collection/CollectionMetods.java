package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import com.mysql.cj.protocol.x.SyncFlushDeflaterOutputStream;

public class CollectionMetods {

	public static void main(String[] args) {

		Collection<Integer> con = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
		System.out.println(con);
		System.out.println(con.remove(20));
		System.out.println(con);
		Collection<Integer> con2 = new ArrayList<>(List.of(1, 2, 3, 4));

		con2.remove(3);

		con.addAll(con2);
		System.out.println(con);

		con.removeAll(con2);
		System.out.println(con);
		con2.clear();
		System.out.println(con2);

		System.out.println("***");
		Collection<Integer> c = new ArrayList<>();
		c.add(10);
		c.add(20);

		System.out.println(c.remove(50));
		System.out.println(c);

		System.out.println("duplicate elements exicts ");
		Collection<Integer> c1 = new ArrayList<>(Arrays.asList(10, 20, 10, 30, 10));

		System.out.println(c1.remove(10));
		System.out.println(c1);
		System.out.println("duplicate elements exicts using remove all");
		Collection<Integer> c2 = new ArrayList<>(Arrays.asList(10, 20, 10, 30, 10));

		Collection<Integer> c3 = Arrays.asList(10);

		System.out.println(c2.removeAll(c3));
		System.out.println(c2);
		System.out.println("collection is empty");
		Collection<Integer> c4 = new ArrayList<>();

		// System.out.println(c4.clear()); CE
		Collection<Integer> c5 = new ArrayList<>(Arrays.asList(10, 20, 30));

		Collection<Integer> c6 = new ArrayList<>(Arrays.asList(20, 30));

		c5.removeAll(c6);

		System.out.println(c5);
		System.out.println(c6);
		System.out.println("converting collection to array");
		Collection<String> co1 = new ArrayList<>(Arrays.asList("ahhile", "maruthi", "anji"));
		// converting arraylist to array
		Object[] obj = co1.toArray();
		System.out.println(obj);
		// print the array
		System.out.println(Arrays.toString(obj));
		// data type of array
		System.out.println(obj.getClass().getSimpleName());
		// data type of collection
		System.out.println(co1.getClass().getSimpleName());
		for (Object obj1 : obj) {
			System.out.println(obj1);
		}
		// if we wanto convert a specific datat type use like this
		String[] str = co1.toArray(new String[co1.size()]);
		for (String s : str) {
			System.out.println(s);
		}
		System.out.println("array to collection");

		Integer[] arr = { 40, 50, 60, 70 };

		List<Integer> list = Arrays.asList(arr);

		System.out.println(list);

		Integer[] arr1 = { 40, 50, 60, 70 };

		Collection<Integer> co = new ArrayList<>(Arrays.asList(arr1));

		co.add(80);
		co.remove(40);

		System.out.println(co);
		Collection<Integer> con1 = new ArrayList<>(Arrays.asList(1,2,3,4,5));
		Collection<Integer> con3 = new ArrayList<>(Arrays.asList(2,3,4,6));
		con1.retainAll(con3);
		System.out.println(con1);
		System.out.println(con3);
		

	}
}
