package myclass;
import java.util.Scanner;

public class SalaryDemo{
	public static void main(String[]args) {
	Scanner obj = new Scanner(System.in);
	int  bs,Gs,HRA,DA;
	System.out.println ("Enter your basic salary=") ;
	bs=obj.nextInt();
	if(bs<1500)
	{
		HRA=10/100*bs;
		DA=90/100*bs;
	}
	else
	{
		HRA=500;
		DA=98/100*bs;
	}
	Gs=bs+HRA+DA;
		System.out.println("Total gross salary="+Gs);
	}
}
	
	
	
	
	        