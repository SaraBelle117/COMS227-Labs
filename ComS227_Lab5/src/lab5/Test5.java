package lab5;
import java.util.*;

/**
 * 
 * @author Sara Theriault
 * Checkpoint 1
 * Lab 5
 * Com S 227
 *
 */

public class Test5 {
	
	private Test5() {
		
	}
	
	public static void main(String[] args) {

		System.out.println("Expected: ST, Actual: " + returnInitials("Sara Theriault"));
		System.out.println("Expected: EdHvdS, Actual: " + returnInitials("Edna del Humboldt von der Schooch"));
		System.out.println("Expected: 0, Actual: " + findIndexVowel("aeiou"));
		System.out.println("Expected: -1, Actual: " + findIndexVowel("pvghl"));
	}
/**
 * Given name converts to only initials (string)
 * @param name, given full name
 * @return string with initials only
 */

private static String returnInitials(String name) {
	Scanner scnr = new Scanner(name);
	String outString = "";
	String temp;
    scnr.useDelimiter("\\s");
    while(scnr.hasNext()) {
    	temp = scnr.next();
    	outString += (temp.substring(0,1));
    }
	return outString;
}

/**
 * given word, find the index of first vowel
 * @param word given 
 * @return index of first vowel
 */
private static int findIndexVowel(String word) {
	char ch;
	for(int i = 0; i < word.length(); i++) {
		ch = word.charAt(i);
		if("aeiouAEIOU".indexOf(ch) >= 0) {
			return i;
		}
	}
	return -1;
}


}
