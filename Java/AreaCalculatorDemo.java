package myclass;

public class AreaCalculatorDemo {

	    void area(int side) {
	        System.out.println("Area of Square = " + (side * side));
	    }

	    void area(int length, int breadth) {
	        System.out.println("Area of Rectangle = " + (length * breadth));
	    }

	    public static void main(String[] args) {

	        AreaCalculatorDemo obj = new AreaCalculatorDemo();

	        obj.area(5);
	        obj.area(10, 20);
	    }
	}

