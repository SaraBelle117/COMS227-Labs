package lab2;

/**
 * A RabbitModel is used to simulate the growth
 * of a population of rabbits. 
 */
public class RabbitModel
{
  // add instance variables as needed
	private int population; //rabbit population
	private int lastYear; 
	private int yearBefore;
  
  /**
   * Constructs a new RabbitModel.
   */
  public RabbitModel()
  {
	  population = 1;  
	  lastYear = 1;
	  yearBefore = 0;
  } 
 
  /**
   * Returns the current number of rabbits.
   * @return
   *   current rabbit population
   */
  public int getPopulation()
  {
    // - returns a dummy value so code will compile
    return population;
  }
  
  /**
   * Updates the population to simulate the
   * passing of one year.
   */
  public void simulateYear()
  {
	  /*
	  population = lastYear + yearBefore;
	  yearBefore = lastYear;
	  lastYear = population; */
	  yearBefore = lastYear + population;
	  lastYear = population;
	  population = yearBefore;
  }
  
  /**
   * Sets or resets the state of the model to the 
   * initial conditions.
   */
  public void reset()
  {
	 lastYear = 1;
	 yearBefore = 0;
	 population = lastYear + yearBefore;
  }
}