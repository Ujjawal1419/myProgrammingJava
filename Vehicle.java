package abstractClassProgram;

public abstract class Vehicle {
	      static String brand="TATA";
	      String model;
	      double price;
	      static
	      {
	    	  System.out.println("Static block");
	    	 
	      }
	      {
	    	  System.out.println("Non-Static block");
	      }
	      
	      Vehicle(){
	    	  
	      }
	      Vehicle(String model, double price){
	    	  this.model=model;
	    	  this.price=price;
	      }
	      public abstract void start();
	      public abstract void stop();
	      public void drive() {
	    	  System.out.println("Drive Vehicle");
	      }
	      public void accelerate() {
	    	  System.out.println("Accelerate Vehicle");
	    	  
	      }
	    public String getDetails() {
	    	return "Brand: "+brand+"\tModel: "+model+"\tPrice: "+price;
	    }

}
