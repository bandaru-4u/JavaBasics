package Collections;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> al =new ArrayList<String>();
		al.add("A");
		al.add("B");
		al.add("C");
		System.out.println(al);
		System.out.println("Size of ArrayList "+al.size());
		al.remove(0);
		System.out.println("Array List Items after removal "+al);
		al.add(0, "ZZ");
		System.out.println("UnSorted ArrayList "+al);
		al.sort(null);
		System.out.println("Sortede ArrayList "+al);
System.out.println("Check for ArrayEmpty "+al.isEmpty());
System.out.println("Check for item ZZ in Array List "+al.contains("ZZ"));
System.out.println("Check for index of item ZZ "+al.indexOf("ZZ"));
ArrayList<String> al1=(ArrayList<String>)al.clone();
al1.remove(0);
System.out.println("Cloned ArrayList "+al1);
System.out.println(al.equals(al1));
	}
}
