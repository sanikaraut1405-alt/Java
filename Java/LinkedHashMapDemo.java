package com.Sanika;

import java.util.LinkedHashMap;
public class LinkedHashMapDemo{ 


		public static void main(String[]args) {
			LinkedHashMap<Integer,String> students = new LinkedHashMap<Integer,String>();
			students.put(101,"Rahul");
			students.put(102, "Ram");
			students.put(103,"Ron");
			students.put(104, "Rahul");
			System.out.println(students);
			
		}
	}       
