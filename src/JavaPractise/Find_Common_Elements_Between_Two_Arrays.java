package JavaPractise;
import java.util.HashSet;

public class Find_Common_Elements_Between_Two_Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 1, 2, 3, 4 };
		int[] b = { 3, 4, 5, 6 };

HashSet<Integer> h1 = new HashSet<Integer>();
HashSet<Integer> h2 = new HashSet<Integer>();
 
 for(int i: a) h1.add(i);
 
 for(int j: b) if(h1.contains(j)) h2.add(j);

 System.out.println(h2);
	}
}
