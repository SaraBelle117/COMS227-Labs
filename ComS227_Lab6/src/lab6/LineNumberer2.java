package lab6;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LineNumberer2{
	
  public static void main(String[] args) throws FileNotFoundException{

    File file = new File("story.txt");
	//File file = new File("../project6/SimpleLoops.java");
    Scanner scanner = new Scanner(file);
    int lineCount = 1;

    while (scanner.hasNextLine())
    {
      String line = scanner.nextLine();
      System.out.print(lineCount + " ");
      System.out.println(line);
      lineCount += 1;
    }
    scanner.close();
    
    File file2 = new File("story.txt");
    System.out.println(file2.exists());          // true if the file exists
    System.out.println(file2.getName());         // name of the file 
    System.out.println(file2.getAbsolutePath()); // absolute path to the file
    System.out.println(file2.length());          // size of the file
  }
}
