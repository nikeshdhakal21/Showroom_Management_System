package Showroom.info;

import java.util.Scanner;

public class Showroom implements Utility {
	String showroom_name;
	String showroom_address;
	String manager_name;
	int total_employee;
	int totalCar_inStock;

	@Override
	public void getDetails() {
		System.out.println("Showroom Name:"+showroom_name);
		System.out.println("Showroom Address:"+showroom_address);
		System.out.println("Showroom Manager Name:"+manager_name);
		System.out.println("Total Number of Employee:"+total_employee);
		System.out.println("Total Number of Cars In Stock:"+totalCar_inStock);
		
		
	
		
		
	}

	@Override
	public void setDetails() {
		Scanner sc = new Scanner(System.in);
      System.out.println("Enter Showroom Details............");
      System.out.println();
      System.out.println("Showroom Name:");
      showroom_name = sc.nextLine();
      System.out.println("Showroom Address:");
      showroom_address = sc.nextLine();
      System.out.println("Showroom Manager Name:");
      manager_name = sc.nextLine();
      System.out.println("Total No of Employee:");
      total_employee = sc.nextInt();
      System.out.println("Total no of cars : ");
      totalCar_inStock = sc.nextInt();
		
	}
	
	

}
