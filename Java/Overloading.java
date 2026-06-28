package com.Sanika;

public class Overloading {

	Employee() {
		System.out.println("Default");
	}
Employee(String name) {
	System.out.println("Name :" +name);
	
}
Employee(String name,int salary) {
	System.out.println("Name:"+name);
	System.out.println("salary"+salary);
	
}
public static void main (String[] args) {
	Employee obj1= new Employee();
	Employee obj2= new Employee("Sahil");
	Employee obj3 = new Employee("Meghana",22);
} 
}


 