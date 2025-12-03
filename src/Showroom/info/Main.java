package Showroom.info;

import java.util.Scanner;

interface Utility {
	public void getDetails();
	public void setDetails();

}



public class Main {
	static void manu() {
		System.out.println("####----Welocme TO Showroom Management System----####");
		System.out.println();
		System.out.println();
		
		
		System.out.println("1].Add Showrooms    2].Add Employees    3].Add Cars");
		
		System.out.println("4].Get Showrooms      5].Get Employees  6].Get Cars");
		
		
		System.out.println();
		System.out.println();
		
		System.out.println("**Enter 0 For Exit**");
	}
	
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		Showroom showroom[] = new Showroom[10];
		Employee employee[]= new Employee[10];
		Cars car[]= new Cars[10];
		
		int car_count =0;
		int showroom_count = 0;
		int employee_count = 0;
		int choice = 20;
		while(choice!=0) {
			manu();
			choice = sc.nextInt();
			
			
			while (choice!=7 &&choice!=0) {
				
				switch (choice) {
				case 1: 
					showroom[showroom_count]=new Showroom();
					showroom[showroom_count].setDetails();
					showroom_count++;
					System.out.println();
					System.out.println("1].Add New Showroom");
					System.out.println("7].Return  To Menu");
					choice = sc.nextInt();
					break;
					
				
	                
				case 2: 
					employee[employee_count]=new Employee();
					employee[employee_count].setDetails();
					employee_count++;
					System.out.println();
					System.out.println("2].Add New Employee");
					System.out.println("7].Return  To Menu");
					choice = sc.nextInt();
					break;

				case 3: 
					car[car_count]= new Cars();
					car[car_count].setDetails();
					car_count++;
					System.out.println();
					System.out.println("1].Add New Car");
					System.out.println("7].Return  To Menu");
					choice = sc.nextInt();
					break;
					
					
				case 4:
					for (int i=0;i<showroom_count; i++) {
						showroom[i].getDetails();
					}
					System.out.println();
					System.out.println("7].Return To Menu");
					System.out.println("0].EXIT");
					choice = sc.nextInt();
					break;
					
				case 5:
					for (int i=0;i<employee_count; i++) {
						employee[i].getDetails();
					}
					System.out.println();
					System.out.println("7].Return To Menu");
					System.out.println("0].EXIT");
					choice = sc.nextInt();
					break;
					
				case 6:
					for (int i=0;i<car_count; i++) {
						car[i].getDetails();
					}
					System.out.println();
					System.out.println("7].Return To Menu");
					System.out.println("0].EXIT");
					choice = sc.nextInt();
					break;
					
					default:
						System.out.println("Enter Valid Choice..");
						break;

					
				}
				
			}
			
			
		}
		
	}

}
