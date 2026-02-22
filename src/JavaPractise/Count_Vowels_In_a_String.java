package JavaPractise;

public class Count_Vowels_In_a_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "hello world";
		char[] ch = str.toLowerCase().toCharArray();
		char[] ch1 = { 'a', 'e', 'i', 'o', 'u' };

		int count = 0;
		/*
		 * for (char c : input.toLowerCase().toCharArray()) { if (vowel.indexOf(c) !=
		 * -1) { count++; } }
		 */

		for (char c : ch) {
			for (char k : ch1) {
				if (c == k) {
					count = count + 1;
					break;
				}
			}
		}

		System.out.println(count);

	}

}
