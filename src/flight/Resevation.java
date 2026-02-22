package flight;
import java.util.*;
public class Resevation {
	int totalseats=50;
	int currentprice=5000;
	List<Passenger> passengers=new ArrayList<>();
	
	public void book(String name,int age,int seats,String gender,String flightname) {
		
		if(seats<totalseats) {
			double totprice=currentprice*seats;
			Passenger p=new Passenger(name,age,seats,totprice,gender,flightname);
			passengers.add(p);
			totalseats-=seats;
			currentprice+=200*seats;
			System.out.println("Booking successful ID:"+p.id+"Name:"+name+" | seats:"+seats);
			System.out.println("total price:"+totprice);
		}
		else {
			System.out.println("No seats available!");
		}
	}
	
	public void cancel(int cancelid) {
		Passenger tocancel=null;
		for(Passenger p:passengers) {
			if(cancelid==p.id) {
				tocancel=p;
				break;
			}
		}
		if(tocancel!=null) {
			System.out.println("Refund amount:"+tocancel.totprice);
			System.out.println("ticked cancelled ID:"+tocancel.id);
			passengers.remove(tocancel);
		}
		else {
			System.out.println("Wrong id number....  please enter valid number to cancel tickets!");
		}	
	}
	
	public void printdetails() {
		System.out.println("current price:"+currentprice);
		System.out.println("total seats remaining:"+totalseats);
		if(passengers.isEmpty()) {
			System.out.println("no passengers have booked yet!");
		}
		else {
			for(Passenger p:passengers) {
				System.out.println(p);
			}
		}
	}
}


