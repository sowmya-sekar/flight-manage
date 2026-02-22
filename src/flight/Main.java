package flight;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Resevation reserve=new Resevation();
		 while (true) {
	            System.out.println("\n===== FLIGHT TICKET RESERVATION SYSTEM =====");
	            System.out.println("1. Book Ticket");
	            System.out.println("2. Cancel Ticket");
	            System.out.println("3. Print Flight Details");
	            System.out.println("4. Exit");
	            System.out.print("Enter choice: ");
	            int ch = sc.nextInt();
	            
	            switch (ch) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter Gender: ");
                    String gender = sc.next();
                    System.out.print("Enter Flight Name: ");
                    String flight = sc.next();
                    System.out.print("Enter Seats Required: ");
                    int seats = sc.nextInt();
                    reserve.book(name, age, seats,gender, flight);
                    break;
                case 2:
                    System.out.print("Enter Passenger ID to cancel: ");
                    int id = sc.nextInt();
                    reserve.cancel(id);
                    break;
                case 3:
                    reserve.printdetails();
                    break;
                case 4:
                    System.out.println("✈️ Thank you for using the Flight Reservation System!");
                    return;
                default:
                	System.out.println("Invalid choice! Try again.");
	            }
	        }            
	}
}
