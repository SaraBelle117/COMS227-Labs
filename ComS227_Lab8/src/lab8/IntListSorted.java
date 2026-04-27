package lab8;

/**
 * Subclass of IntList that guarantees that the elements are always
 * in ascending order.
 * 
 * Checkpoint 1
 * Okay, now complete these two tasks and show your TA. You can test 
 * your code by changing your IntListTest to use an IntListSorted instance
 * instead of an IntList.
 * 
 * You see that your new IntListSorted can find the minimum and maximum 
 * values in the list in a much simpler and faster way than the superclass
 *  can. Override these methods with this faster approach. Modify your 
 *  IntListTest class to use an IntListSorted instance instead of an
 *  IntList and try it out.
 *   
 *   Besides overriding superclass functionality, subclasses can add
 *   functionality not available to the superclass. Write a method 
 *   getMedian that returns the middle element of an IntListSorted. 
 *   (Note: When the list contains an even number of items, just return
 *   the last element in the first half of the list, i.e., the element 
 *   right before the "center" of the list. For example, in the case of 
 *   [0, 1, 3, 10], 1 should be returned.) Demonstrate your code by adding 
 *   additional statements to IntListTest.
 */
public class IntListSorted extends IntList
{
  /**
   * Constructs an empty list.
   */
  public IntListSorted()
  {
    super();
  }
  
  /**
   * Adds a new item to this list, inserting it so that
   * the list remains sorted.
   */
  @Override
  public void add(int newItem)
  {
    if (size() == 0 || get(size() - 1) <= newItem)
    {
      super.add(newItem);
    }
    else
    {
      int i = size();
      while (i > 0 && newItem < get(i - 1))
      {
        i -= 1;
      }
      
      // now i is 0, or newItem >= list[i - 1], so put the new
      // element at position i
      super.insert(i, newItem);
    }
  }
  
  /**
   * Inserts a new item in this list, inserting it so that
   * the list remains sorted.  (The given index is ignored.)
   */
  @Override
  public void insert(int index, int newItem)
  {
    this.add(newItem);
  }
  
  /**
   * @Override
   * Checkpoint 2 
   * 
   * Find max val in list
   * @return max val
   */
  public int getMaxiumum() {
	  return get(size() - 1);
  }
  
  /**
   * @Override
   * Checkpoint 2 
   * 
   * Find min val in list
   * @return min val
   */
  public int getMiniumum() {
	  return get(0);
  }
  
  /**
   * Find middle value in list
   * @return median value
   */
  public int getMedian() {
	  if(size() % 2 == 0) {
		  return get(size()/2 - 1);
	  }
	  else {
		  return get(size()/2);
	  }
	  
  }
  
}
