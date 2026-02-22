package JavaPractise;


public class Longest_Word_In_A_Sentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "Java is a powerful programming language";

		String [] str = input.trim().split(" ");
			int wordlength = 0;
			String longestWord="";
		for(String words: str)
		{
			if(words.length()>wordlength)
			{
				wordlength=words.length();
				longestWord=words;
			}
		}
		System.out.println(longestWord+" "+wordlength);
	}
}