package abstractClassProgram;

public class ElectricCar extends Car {

	int volt;
	ElectricCar(){
		
	}
	ElectricCar(String model, double price, int hp, int volt){
		super(model, price, hp);
		this.volt=volt;
	}

	@Override
	public void openGate() {
		System.out.println("Open Gate in ElectricCar");
	}
	@Override
	public void start() {
		System.out.println("Start ElectricCar");
		
	}
	@Override
	public void stop() {
		System.out.println("Stop ElectricCar");
	}
	public void charge() {
		System.out.println("Charge the electriccar");
	}
	@Override
	public String getDetails() {
		return super.getDetails()+"\tVolt: "+volt;
	}

}
