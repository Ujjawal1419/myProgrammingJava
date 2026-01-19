package abstractClassProgram;

public abstract class Car extends Vehicle {
	int hp;
	Car(){
		
	}
	Car(String model, double price, int hp){
		super(model,price);
		this.hp=hp;
	}
	
	public abstract void openGate();
	
	public void playMusic() {
		System.out.println("Play Music In car");
	}
	@Override
	public String getDetails() {
		return super.getDetails()+"\tHP: "+hp;
	}

}
