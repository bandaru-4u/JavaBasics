package JavaPractise;

import java.util.Scanner;

public class Occurence_Of_Substring_RAD_in_RADRADRAD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s= new Scanner(System.in);
//System.out.println("Enter Value");
String original = "RADRADRAD";
String sub = "RAD";
int a= original.length()-sub.length();
int count=0;
for(int i =0;i<=a;i++)
{
	if(original.substring(i,i+sub.length()).equalsIgnoreCase(sub))
	{
count++;
	}
}

System.out.println(count);
	}
}


/*Another approach using index method.
 * 
 * package JavaPractise;

//import java.util.Scanner;

public class Temp {

	public static void main(String[] args) {
		
		String original ="RAD1RAD1RAD";
		String sub = "RAD";
int count = 0;
int n = original.indexOf(sub);
		while(n!=-1) {
			count++;
			n=original.indexOf(sub, n+sub.length());
		}
		System.out.println(count);
	}
}
*/
