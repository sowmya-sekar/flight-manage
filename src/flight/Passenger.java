package flight;
import java.util.*;
public class Passenger {
	static int idcounter=1;
	int id;
	String name;
	int age;
	int seats;
	double totprice;
	String gender;
	String flightname;
	
	Passenger(String name,int age,int seats,double totprice,String gender,String flight){
		this.id=idcounter++;
		this.name=name;
		this.age=age;
		this.seats=seats;
		this.gender=gender;
		this.flightname=flight;
		this.totprice=totprice;
	}
	
	public String toString() {
		return "ID:"+id+"name:"+name+"age:"+age+"seats booked:"+seats+"gender:"+gender+"flight name:"+flightname;
	}
	
}

