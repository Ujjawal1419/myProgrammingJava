package abstractClassProgram;

public class Driver {
	public static void main(String[] args) {
		Vehicle v1=new ElectricCar("Safari", 123344.45, 200, 400);
		v1.start();
		v1.stop();
		v1.drive();
		System.out.println(v1.getDetails());
		v1.accelerate();
		System.out.println("=================");
		Car c1=(Car)v1;
		c1.openGate();
		c1.playMusic();
		System.out.println(c1.getDetails());
		System.out.println("=================");
		ElectricCar e1=(ElectricCar)v1;
		e1.charge();
		System.out.println(e1.getDetails());
	}

}
