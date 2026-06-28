package myclass;

import java.util.Scanner;

public class CodeDemo {

	public static void main(String[] args) {
		// switch case
	 Scanner obj=new Scanner (System.in);
	 int code;
	 System.out.println("Type 1 for Hello\nType 2 for Hi\n Type3 for bye");
	 System.out.println("Please enter your code");
code=obj.nextInt();
	 switch (code)
	 {
	 case 1 : System.out.println("Hello");
	 break;
	 case 2: System.out.println("Hi");
	 break;
	 case 3:System.out.println("bye");
	 break;
	 default:System.out.println("Plrase check your code");
	 }
	 
	}

}
