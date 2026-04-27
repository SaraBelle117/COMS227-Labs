package library;

import java.util.Date;

public abstract class AbstractItem implements Item {
	
	private String title;
	private Date dueDate;
	private Patron checkedOutTo;
	private double replacementCost;

/**
 * checks if the item is checked out
 * @return if null, false, else true
 */
public boolean isCheckedOut() {
	return dueDate != null;
}

/**
 * returning a book (clears checkedOutTo & dueDate)
 */
public void checkIn() {
	if(isCheckedOut()) {
		checkedOutTo = null;
		dueDate = null;
	}
}

/**
 * stub for renewing a book
 */
public void renew(Date now) {
	//implementation in subclasses
}

/**
 * checks if item is overdue or not based on date
 * @return true if overdue, else false
 */
public boolean isOverdue(Date now) {
	if(!isCheckedOut()) {
		return false;
	}
	return now.after(dueDate);
}

	
/**	
 * compares title with another title (for sorting)
 */
public int compareTo(Item other) {
  return title.compareTo(other.getTitle());
  }

/**
 * get item title
 */
public String getTitle() {
	return title;
}

/**
 * get item due date
 */
public Date getDueDate() {
	return dueDate;
}

/**
 * get patron who checked out the item
 */
public Patron getPatron() {
	return checkedOutTo;
}

/**
 * calculates fine for overdue item
 * @return fine amount calculated
 */
public double getFine(Date now){
  if (isCheckedOut() && isOverdue(now)){
	//calculate how overdue the book is
    double howLate = now.getTime() - dueDate.getTime();
    
    int millisPerDay = 24 * 60 * 60 * 1000;
    int daysLate = (int) Math.ceil(howLate / millisPerDay);
    
    //BOOK:
    //return daysLate * .25;
    //DOCUMENTARY & MOVIE
    double fine = 3 + daysLate * .50;
    return Math.min(fine, replacementCost);  
  }
  else
  {
	//will return 0 if the book is not checked out or overdue
    return 0;
  }
}

}
