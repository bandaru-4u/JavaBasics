package Collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import java.util.Set;

public class HashMapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
HashMap<Integer,String> hm = new HashMap<Integer,String>();
hm.put(1, "One");
hm.put(2,"Two");
hm.put(3,"Three");
hm.put(4,"Four");
hm.remove(4);
System.out.println(hm);
System.out.println(hm.get(2));
Set s1=hm.keySet();
Set s =hm.entrySet();

Iterator is=s.iterator();

while(is.hasNext())
{
Map.Entry mp=	(Map.Entry)is.next();

System.out.println(mp.getKey()+" "+mp.getValue());

}
	}

}
