package JavaPractise;

import java.util.Map;

public class Temp {

	public static void main(String[] args) {

		Map<String, Integer> map = Map.of( "Alice", 25, "Bob", 30, "Charlie", 35 );
		
	int n =	map.values().stream().max(Integer::compare).orElseThrow();
System.out.println(n);

	}
		
	

		}
		

