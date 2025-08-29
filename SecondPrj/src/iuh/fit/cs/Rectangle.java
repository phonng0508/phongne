/**
 * @description Rectangle.java
 * @author Admin
 * @version 1.0
 * @created Aug 29, 2025
 */
package iuh.fit.cs;

public class Rectangle {
	private double length;
	private double width;
	public double getArea(){
		return length * width;
	}
	
	public double getPerimeter(){
		return (length + width) * 2;
	}
	
	public double getLength() {
		return length;
	}
	
	public double getWidth() {
		return width;
	}

	public Rectangle() {
		
	}

	public Rectangle(double length, double width) {
		if(length < 0 || width < 0) {
			throw new IllegalArgumentException("Length and width must be greater than 0");
		}
		this.length = length;
		this.width = width;
	}

	public void setLength(double newVal) {
		if(newVal < 0) {
			throw new IllegalArgumentException("Length must be greater than 0");
		}
		this.length = newVal;
	}

	public void setWidth(double newVal) {
		if(newVal < 0) {
			throw new IllegalArgumentException("Width must be greater than 0");
		}
		this.width = newVal;
	}

	@Override
	public String toString() {
		return "Rectangle [length=" + length + ", width=" + width + "]";
	}
	
	
	
}
