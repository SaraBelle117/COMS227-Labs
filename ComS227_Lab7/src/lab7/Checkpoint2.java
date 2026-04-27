package lab7;

import java.io.File;

public class Checkpoint2 {
	/**
	 * Using listAllFiles as a guide, write a method that
	 *  has one File argument: if the argument is a 
	 *  directory, the method returns the total number of 
	 *  files below it. If the argument represents a file, 
	 *  the method just returns 1. 
	 *  
	 *  public static int countFiles(File f) { ...
	 *  
	 *  A mason is using rectangular bricks to make a walkway. 
	 *  He has bricks that are 3 feet long and bricks that are 
	 *  1 foot long. If the walkway is a total of n feet long,
	 *   how many different ways are there to lay out bricks 
	 *   for the walkway? 
	 *   
	 *   Tip: What if n is 100? He can start with a 1-foot brick
	 *    (and then do 99 feet more) or else he can start with a 
	 *    3-foot brick (and then do 97 feet more)
	 *   
	 */
	
	public static void main(String[] args) {
		File rootDirectory = new File("../project6");
	    System.out.println(fileCounter(rootDirectory));
	    
	    System.out.println(patternCounter(5));
		
	}
	
	public static int fileCounter(File file) {
		if(!file.isDirectory()) {
			return 1;
		}
		else {
			int count = 0;
			File[] fileList = file.listFiles();
			for(int i = 0; i < fileList.length; i++) {
				count += fileCounter(fileList[i]);
			}
			return count;
		}
	}
	
	public static int patternCounter(int n) {
		
		if(n < 0 ) {
			return 0; 
		}
		else if(n == 0) {
			return 1;
		}
	
		else {
			int count = 0;
			count += patternCounter(n - 3);
			count += patternCounter(n - 1);
			
			return count;
		}
	}

}
