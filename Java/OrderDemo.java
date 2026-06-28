package myclass;

import java.util.Scanner;

public class OrderDemo{

	public static void main(String[] args) {
		// sorting array
		Scanner obj=new Scanner(System.in);
		int a[]=new int[100],i,j,temp,size;
		System.out.println("Enter the size of array=");
size=obj.nextInt();
System.out.println("Enter the array elements=");
for(i=0;i<size;i++)
{
	a[i]=obj.nextInt();
}
System.out.println("Printing 1D array:");
for(i=0;i<size;i++)
{
	System.out.println(a[i]+"\t");
}
for(i=0;i<size;i++)
{
	for(j=i+1;j<size;j++)
	{
		if(a[i]>a[j])
		{
			temp=a[i];
			a[i] = a[j];
			a[j]=temp;
		}
	}
}
System.out.println("\nPrinting sorted array in ascending order:");
for(i=0;i<size;i++)
{
	System.out.println(a[i]+"\t");
}
System.out.println("\nPrinting sorted array in descending order:");
	for(i=size-1;i>=0;i--)
	{
		System.out.println(a[i]+"\t");
	}
	}
}

	
	
	
	

