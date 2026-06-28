package com.Sanika;
class BoilWater extends Thread {
	public void run() {
		System.out.println("Boiling Water");
	}
}
class HeatMilk extends Thread {
	public void run() {
		System.out.println("Heating Milk");
	}
}
class GrindCoffee extends Thread {
	public void run() {
		System.out.println("Grinding Coffe");
	}
}

public class CoffeMachine {
	public static void main(String[]args) {
		BoilWater t1 = new BoilWater();
		HeatMilk t2 = new HeatMilk();
		GrindCoffee t3 =new GrindCoffee();
		 
		t1.start();
		t2.start();
		t3.start();
	} 
}
  