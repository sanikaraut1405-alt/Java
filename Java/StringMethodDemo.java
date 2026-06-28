package com.Sanika;

public class StringMethodDemo {

	public static void main(String[]args) {
		String text =" Hello Java World";
		System.out.println("Original String:"+text);
		System.out.println("Length:"+text .length());
		System.out.println("Uppercase:"+text.toUpperCase());
		System.out.println("Lowercase:"+text.toLowerCase());
		System.out.println("Character at index 4:"+text.charAt(4));
		System.out.println("Contains 'Java':" +text.contains("Java"));
		System.out.println("Starts with 'Hello':" +("Hello"));
		System.out.println("Ends with'World':"+text.endsWith("World"));
		System.out.println("Index of 'Java':"+text.indexOf("Java"));
		System.out.println("Last Index Of'o':"+text.lastIndexOf("o"));
		System.out.println("Substring(6):"+text.substring(6));         
		System.out.println("Substring(6,10):"+text.substring(6,10));
		
		
		System.out.println("Replace:"+text.replace("Java","Python"));
		System.out.println("Is Empty:"+text.isEmpty());
		String space=" Java ";
		System.out.println("Trim:"+space.trim()+"");
		
		String fruits="Apple,Mango,Banana";
		String[]arr=fruits.split(",");
		System.out.println("Split Result:");
		for(String fruit: arr) {
			System.out.println(fruit);
		}
		String joined=String.join("-","Java","Python","C++");
		System.out.println("Join:"+joined);
		System.out.println("Replace:"+"hi".repeat(3));
		}
	}

