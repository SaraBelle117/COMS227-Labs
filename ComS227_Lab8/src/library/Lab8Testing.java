package library;

import java.util.Date;

/**
 * Checkpoint 2
 * @author saratheriault
 *
 */

public class Lab8Testing {
	
		public static void main(String[] args) {
			
			//TODO: Add more unit tests
		
			System.out.println();
			Book bookie = new Book("The Hobbit");
			Date today = new Date();
			Patron guest = new Patron();
			bookie.checkOut(guest, today);
			System.out.println(bookie.getTitle());
			System.out.println(bookie.isCheckedOut());
			System.out.println(bookie.getFine(today));
			System.out.println(bookie.isOverdue(today));
			
			System.out.println();
			Documentary doc = new Documentary("My Octopus Teacher", 15, 89);
			doc.checkOut(guest, today);
			System.out.println(doc.getTitle());
			System.out.println(doc.isCheckedOut());
			System.out.println(doc.getFine(today));
			System.out.println(doc.isOverdue(today));
			
			System.out.println();
			Movie mov = new Movie("The Lord of the Rings", 20, 113);
			mov.checkOut(guest, today);
			System.out.println(mov.getTitle());
			System.out.println(mov.isCheckedOut());
			System.out.println(mov.getFine(today));
			System.out.println(doc.isOverdue(today));
			
			System.out.println();
			ReferenceItem itemie = new ReferenceItem("A thing");
			itemie.checkOut(guest, today);
			System.out.println(itemie.getTitle());
			System.out.println(itemie.isCheckedOut());
		}
			
		
	

}
