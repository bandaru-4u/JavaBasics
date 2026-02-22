package JavaPractise;



public class Count_Words_In_A_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str =" Hi Are you there";
		String[] s = str.trim().split(" ");
		System.out.println("Number of Words are "+s.length);
	}
}