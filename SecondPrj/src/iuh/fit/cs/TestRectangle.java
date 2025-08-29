/**
 * @description TestRectangle.java
 * @author Admin
 * @version 1.0
 * @created Aug 29, 2025
 */
package iuh.fit.cs;

import java.util.Scanner;

public class TestRectangle {	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Length: ");
		double length = sc.nextDouble();
		
		System.out.println("Enter Width: ");
		double width = sc.nextDouble();
		
		Rectangle rectangle = new Rectangle(length, width);
        
        System.out.printf("Perimeter: %.2f%n", rectangle.getPerimeter());
        System.out.printf("Area: %.2f%n", rectangle.getArea());
        System.out.println("Rectangle: " + rectangle.toString());
	}
}
