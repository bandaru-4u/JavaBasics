package JavaPractise;

import java.util.HashMap;

public class Duplicate_Elements_In_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a= {1,2,3,2,3,4,1,1,2};
		
			HashMap<Integer,Integer> hm= new HashMap<Integer,Integer>();
			for(int num: a)
			{
				hm.put(num, hm.getOrDefault(num, 0)+1);
			}
			
		System.out.println("Duplicate Values are");
		hm.forEach((key,value) -> {
		if(value>1)
		{ System.out.println(key); }
		});
		
		System.out.println("Below is the count of duplicate numbers");
		
		hm.forEach((key,value) -> {
			if(value>1)
			{
				System.out.println("Duplicate Value is "+key+" repeated "+value+" times");
			}});
		}
	}
