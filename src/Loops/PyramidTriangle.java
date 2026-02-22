package Loops;

public class PyramidTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int  a=1;
		for(int i=4; i>=1; i--) {
			

			for(int j=1; j<=i; j++) {
				System.out.print(a+"\t" );
				a++;
			}
			System.out.println();
		}
	
}

}