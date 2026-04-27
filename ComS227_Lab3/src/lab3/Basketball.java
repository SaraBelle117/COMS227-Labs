package lab3;

public class Basketball {
	
	/**
	 * diameter of basketball
	 */
	private double diameter;
	
	/**
	 * inflated status (true: inflated)
	 */
	private boolean isInflated;
	
	
	/**
	 * @param givenDiameter
	 */
	public Basketball(double givenDiameter) {
		diameter = givenDiameter;
		isInflated = false;
	}
	
	public boolean isDribbleable() {
		return isInflated;
	}
	
	public double getDiameter() {
		return diameter;
	}
	
	public double getCircumference() {
		return 0;
	}
	
	public void inflate() {
		isInflated = true;
	}

}
