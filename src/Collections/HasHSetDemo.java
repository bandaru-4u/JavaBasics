package Collections;

import java.util.HashSet;
import java.util.Iterator;

public class HasHSetDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		HashSet<String> hs = new HashSet<String>();

		hs.add("A");
		hs.add("B");
		hs.add("C");
		System.out.println(hs);
	System.out.println("Size of hash set "+hs.size());	
	System.out.println("Is Empty " +hs.isEmpty());
	System.out.println("Contains AA "+hs.contains("A"));
	hs.remove("A");
	System.out.println("After removing A "+hs);   
HashSet<String> hs1=(HashSet<String>) hs.clone();
System.out.println("Cloned "+hs1);
Iterator<String> is=hs.iterator();
while(is.hasNext())
		{
System.out.println(is.next());
	
		}
	} 

}
