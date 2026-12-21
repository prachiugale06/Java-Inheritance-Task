package com.tka.dec18HW_inheritance;
import java.util.Scanner;
public class Metal {
	
	private String MetalName;
	private double weight;
	private double price;
	
	Scanner sc=new Scanner(System.in);
	
	public Metal() {
		MetalName="";
		weight=0;
		price=0;
	}
	
	public Metal(String metalName, double weight, int price) {
		super();
		MetalName = metalName;
		this.weight = weight;
		this.price = price;
	}

	public String getMetalName() {
		return MetalName;
	}

	public void setMetalName(String metalName) {
		MetalName = metalName;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
	
	public void acceptData() {
		System.out.println("Enter Metal Name:");
		MetalName=sc.nextLine();
		
		System.out.println("Enter Weight:");
		weight=sc.nextDouble();
		
		System.out.println("Enter Price:");
		price=sc.nextDouble();
		sc.nextLine();
	}
	
	public void showData() {
		System.out.println("Metal Name:"+MetalName);
		
		System.out.println("Weight:"+weight);
		
		System.out.println("Price:"+price);
		
	}
}
