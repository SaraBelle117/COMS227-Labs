package lab6;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Scanner;
import plotter.Plotter;
import java.io.FileNotFoundException;
import java.io.File;
import plotter.Polyline;

public class PolyReader {
	
	public static void main(String[] args) throws FileNotFoundException{    
		/*Plotter plotter = new Plotter();
	    Polyline p = parseOneLine("red 100 100 200 100 200 200 100 200 100 100");
	    plotter.plot(p);
	    
	    p = parseOneLine("2 blue 250 100 400 350 100 350 250 100");
	    plotter.plot(p); */
		
		
		//String filename = "hello.txt";
	    ArrayList<Polyline> list = readFile("hello.txt");
	    Plotter plotter = new Plotter();

	    for (Polyline p : list)
	    {
	      plotter.plot(p);
	    } 
	  }
	
	 private static Polyline parseOneLine(String line){
		 Scanner scnr = new Scanner(line);
		 int width = 0;
		 String color = "";
		 int x = 0;
		 int y = 0;
		 
		 if(scnr.hasNextInt()) {
			 width = scnr.nextInt();
		 }
		 color = scnr.next();
		 Polyline p = new Polyline(color,width);
		 while(scnr.hasNext()) {
			 x = scnr.nextInt();
			 y = scnr.nextInt();
			 p.addPoint(new Point(x, y));
		 }
		 scnr.close();
		 
		 return p;
	 }
	 
	  private static ArrayList<Polyline> readFile(String filename)
			 throws FileNotFoundException {
		  ArrayList<Polyline> newPoly = new ArrayList<>();
		 File file = new File(filename);
		 Scanner scnr = new Scanner(file);
		 Polyline currPoly = null;
		 while(scnr.hasNextLine()) {
			 String line = scnr.nextLine().trim();
			 if(!line.isEmpty() && !line.startsWith("#")) {
				 newPoly.add(parseOneLine(line));
			 }
		
				 
			 
		 }
		 scnr.close();
		 return newPoly; 
		  } 
	 

}