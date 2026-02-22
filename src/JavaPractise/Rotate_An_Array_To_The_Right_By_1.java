package JavaPractise;

import java.util.Arrays;

public class Rotate_An_Array_To_The_Right_By_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 1, 2, 3, 4, 5 };
		int lastValue = a[a.length - 1];

		for (int i = a.length - 1; i > 0; i--) {
			a[i] = a[i - 1];
		}
		a[0] = lastValue;
		System.out.println(Arrays.toString(a));
	}
}
