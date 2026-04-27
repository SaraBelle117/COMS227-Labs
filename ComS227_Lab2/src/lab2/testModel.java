package lab2;

public class testModel {
	  public static void main(String[] args)
	  {
	    RabbitModel model = new RabbitModel(); //model1
	    //System.out.println("Model 1:");

	    // Check that the initial population is 2
	    System.out.println(model.getPopulation());
	    //System.out.println("Expected 2");

	    // A year goes by...
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    //System.out.println("Expected 3");

	  
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	   // System.out.println("Expected 2");
	    
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    model.simulateYear();
	    System.out.println(model.getPopulation()); 
	    model.simulateYear();
	    System.out.println(model.getPopulation());
	    
	    /*
	    
	    RabbitModel2 model2 = new RabbitModel2(); //model2
	    System.out.println("Model 2:");
	    
	    //check initial pop is 0
	    System.out.println(model2.getPopulation()); 
	    System.out.println("Expected 0");
	    
	    //1 year goes by 
	    model2.simulateYear();
	    System.out.println(model2.getPopulation());
	    System.out.println("Expected 1");
	    
	    //2 years goes by
	    model2.simulateYear();
	    System.out.println(model2.getPopulation());
	    System.out.println("Expected 2");
	    
	    //3 years goes by 
	    model2.simulateYear();
	    System.out.println(model2.getPopulation());
	    System.out.println("Expected 3");
	    
	    //4 years goes by 
	    model2.simulateYear();
	    System.out.println(model2.getPopulation());
	    System.out.println("Expected 4");
	    
	    //5 years goes by 
	    model2.simulateYear();
	    System.out.println(model2.getPopulation());
	    System.out.println("Expected 0"); 
		  
		 RabbitModel3 model3 = new RabbitModel3(); //model1
		 System.out.println("Model 3:");
		 
		    // Check that the initial population is 2
		  System.out.println(model3.getPopulation());
		  System.out.println("Expected 500");
		  
		  //check that the answer is 250
		  model3.simulateYear();
		  System.out.println(model3.getPopulation());
		  System.out.println("Expected 250"); 
		  
		  RabbitModel4 model4 = new RabbitModel4(); //model1
		  System.out.println("Model 4:");
		  model4.simulateYear();
		  System.out.println(model4.getPopulation());
		  model4.simulateYear();
		  System.out.println(model4.getPopulation()); 
		  
		  RabbitModel5 model5 = new RabbitModel5(); //model5
		  System.out.println("Model 5:");
		  System.out.println(model5.getPopulation());
		//  System.out.println("Last year: " + model5.lastYear + " Year before: " + model5.yearBefore);
		  model5.simulateYear();
		  System.out.println(model5.getPopulation());
		 // System.out.println("Last year: " + model5.lastYear + " Year before: " + model5.yearBefore);
		  model5.simulateYear();
		  System.out.println(model5.getPopulation());
		//  System.out.println("Last year: " + model5.lastYear + " Year before: " + model5.yearBefore);
		  model5.simulateYear();
		  System.out.println(model5.getPopulation());
		 // System.out.println("Last year: " + model5.lastYear + " Year before: " + model5.yearBefore);
		  model5.simulateYear();
		  System.out.println(model5.getPopulation());
		//  System.out.println("Last year: " + model5.lastYear + " Year before: " + model5.yearBefore);
		  model5.simulateYear();
		  System.out.println(model5.getPopulation()); */
	    
	  }

}
