package lab8;

public class IntListTest {
	public static void main(String[] args) {
		
	    //IntList list = new IntList(); 
	    IntListSorted list = new IntListSorted();
	      
	    list.add(5);
	    list.add(4);
	    list.add(3);
	    System.out.println(list);
	    System.out.println("Size: " + list.size() + " expected: 3");
	    System.out.println("Min: " + list.getMinimum()+ " expected: 3");
	    System.out.println("Max: " + list.getMaximum()+ " expected: 5");
	    System.out.println("Median: " + list.getMedian()+ " expected: 4");
	    
	    IntListSorted list2 = new IntListSorted();
	      
	    list2.add(2);
	    list2.add(9);
	    list2.add(3);
	    list2.add(1);
	    System.out.println(list2);
	    System.out.println("Size: " + list2.size() + " expected: 4");
	    System.out.println("Min: " + list2.getMinimum()+ " expected: 1");
	    System.out.println("Max: " + list2.getMaximum()+ " expected: 9");
	    System.out.println("Median: " + list2.getMedian()+ " expected: 2");
	   }
}
