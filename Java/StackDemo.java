package com.Sanika;

import java.util.Stack;

public class StackDemo {
public static void main(String[]args) {
	Stack<String> books=new Stack<String>();
	books.push("Python");
	books.push("C++");
	System.out.println("Books in Stack:"+books);
	//top book
	System.out.println("Top Book:"+books.peek());
	//remove books
	System.out.println("Removed books:"+books.pop());
	//remaining books
	System.out.println("Remaining books:"+books);
	
}
}
    