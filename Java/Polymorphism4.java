package com.Sanika;
class Employee5{
	public void work() {
		System.out.println("Employee is working");
	}
}
class developer{
	public void work() {
		System.out.println("Developer is working");
	}
}
public class Polymorphism4 {
public static void main(String[]args) {
	Employee5 e= new Employee5();
	e.work();
}
}
