package Showroom.info;

import java.util.Scanner;

public class Employee extends Showroom implements Utility {
	int employee_id;
	
	String employee_name;
	int employee_age;
	
	String employee_dept;
	@Override
	public void getDetails() {
		System.out.println("Employee Id: "+employee_id);
		System.out.println("Employee Name: "+employee_name);
		System.out.println("Employee Age: "+employee_age);
		System.out.println("Employee Department: "+employee_dept);
		System.out.println("Showrom Name: "+showroom_name);
		
	}
	public void setDetails() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee Details..............");
		System.out.println();
		System.out.println("Employee Id :");
		employee_id=Integer.parseInt(sc.nextLine());

		
		System.out.println("Employee Name :");
		employee_name = sc.nextLine();
		System.out.println("Employee Age :");
		employee_age = Integer.parseInt(sc.nextLine());
		
		System.out.println("Employee Department :");
		employee_dept = sc.nextLine();
		System.out.println("Showroom Name :");
		showroom_name = sc.nextLine();
		
		
	}
	
	

}
