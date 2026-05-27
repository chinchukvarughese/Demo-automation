package basicjava;

import java.util.Scanner;

public class Area {

	

	    // Method to find area of circle
	    static double areaCircle(double radius) {
	        return Math.PI * radius * radius;
	    }

	    // Method to find area of rectangle
	    static double areaRectangle(double length, double width) {
	        return length * width;
	    }

	    // Method to find area of square
	    static double areaSquare(double side) {
	        return side * side;
	    }

	    // Method to find area of triangle
	    static double areaTriangle(double base, double height) {
	        return 0.5 * base * height;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Circle
	        System.out.print("Enter radius of circle: ");
	        double r = sc.nextDouble();
	        System.out.println("Area of Circle = " + areaCircle(r));

	        // Rectangle
	        System.out.print("Enter length and width of rectangle: ");
	        double l = sc.nextDouble();
	        double w = sc.nextDouble();
	        System.out.println("Area of Rectangle = " + areaRectangle(l, w));

	        // Square
	        System.out.print("Enter side of square: ");
	        double s = sc.nextDouble();
	        System.out.println("Area of Square = " + areaSquare(s));

	        // Triangle
	        System.out.print("Enter base and height of triangle: ");
	        double b = sc.nextDouble();
	        double h = sc.nextDouble();
	        System.out.println("Area of Triangle = " + areaTriangle(b, h));

	        sc.close();
	    }
	}
