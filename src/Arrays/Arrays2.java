package Arrays;

public class Arrays2 {

	public static void main(String[] args) {
		int a[][] = { { 2, 4, 5 }, { 3, 6, 7 }, { 1, 8, 9 } };

		int min = a[0][0];
		int columnNo = 0;
		int max = 0;
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if ((a[i][j] < min)) {
					min = a[i][j];
					columnNo = j;
				}
			}
		}
		for (int d = 0; d < 3; d++) {
			max = (a[d][columnNo] > max) ? a[d][columnNo] : max;
		}
		System.out.println(max);
	}
}
