package Showroom.info;

import java.util.Scanner;

public class Cars extends Showroom implements Utility{
	
	String car_name;
	String car_colour;
	int car_price;
	String car_type;
	String car_fule_type;
	String car_transmission;
	
	
	@Override
	public void getDetails() {
		System.out.println("Car Name: "+car_name);
		System.out.println("Car Colour: "+car_colour);
		System.out.println("Car Price: "+car_price);
		System.out.println("Car Type: "+car_type);
		System.out.println("Car Fule Type: "+car_fule_type);
		System.out.println("Car Tramsmisson: "+car_transmission);
		
		
		
	}
	@Override
	public void setDetails() {
		Scanner sc =  new Scanner(System.in);
	    System.out.println("Enter Car Details...............");
	    System.out.println();
	    
	    System.out.println("Car Name:");
	    car_name = sc.nextLine();
	    System.out.println("Car Colour:");
	    car_colour=sc.nextLine();
	    System.out.println("Car Price");
	    car_price=Integer.parseInt(sc.nextLine());
	    System.out.println();
	    System.out.println("Car Type:");
	    car_type = sc.nextLine();
	    
	    System.out.println("Car Fule Type:");
	    car_fule_type = sc.nextLine();
	    System.out.println("Car Transmission:");
	    car_transmission = sc.nextLine();
	    totalCar_inStock++;
	    
	}
	
	
	
	

}
