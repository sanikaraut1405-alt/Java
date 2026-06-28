package com.Sanika;

import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetDemo {
	public static void main(String[]args) {
		HashSet<String> students = new LinkedHashSet<String>();
	students.add("rahul");
	 students.add("Ron");
	 students.add("Ram");
	 students.add("Rahul");
	System.out.println(students);
	}
	
}