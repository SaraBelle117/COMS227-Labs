package lab6;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LineReader {
	public static void main(String[] args) throws FileNotFoundException{
		File file = new File("story.txt");
		Scanner scnr = new Scanner(file);
		int wordCount;
		
		while(scnr.hasNextLine()) {
			wordCount = 0;
			String line = scnr.nextLine();
			Scanner temp = new Scanner(line);
			while(temp.hasNext()) {
				String tempWord = temp.next();
				//System.out.println(tempWord);
				wordCount++;
			}
			temp.close();
		    System.out.print(wordCount + " ");
		    System.out.println(line);
		}
		
	    scnr.close();
	}

}
