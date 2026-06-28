package com.Sanika;
//run time polymorphism
//method overriding
class Women{
	public void work() {
		System.out.println("Women is working");
		
	}
}
class Teacher extends Women {
	public void Work() {
		System.out.println("Teacher is Teaching ");
		
	}
}
public class Polymorphism2 {
	public static void main(String[] args) {
		Women w = new Women();
		w.work();
	}

}
