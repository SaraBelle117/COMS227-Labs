package lab7;

public class BallCounter {
	public static void main(String[] args) {
		int num = 4;
		System.out.println(getPyramidCount(num));
		System.out.println("Expected: 30");
		
	}
	/**
	 * (n * n) + (number of balls in a pyramid of height n - 1).
	 * @param int num given 
	 * @return number of balls in a pyramid
	 */
	public static int getPyramidCount(int n) {
		if(n == 1) { //temp 
			//base case
			return n;
		}
		else {
			
			return (n * n ) + getPyramidCount(n - 1);
		}
	}

}
