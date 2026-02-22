package JavaPractise;

import java.util.HashSet;
import java.util.Set;

public class Remove_Duplicate_Characters_from_A_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "programming";
		StringBuilder sb = new StringBuilder();
		Set<Character> seen = new HashSet<>();
		
		for(char c: input.toCharArray())
		{
			if(!seen.contains(c))
			{
				seen.add(c);
				sb.append(c);
			}
		}
		System.out.println(sb);
	}
}	
